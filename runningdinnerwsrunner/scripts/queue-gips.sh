#!/bin/bash

#
# Reiht GIPS-Läufe (Running Dinner) per Task Spooler (tsp) ein.
# Jede Kombination aus JAR x Problem x Wiederholung wird ein eigener tsp-Job.
#
# Beispiel:
#   ./queue-gips.sh \
#       --jar jars/gips-v1.jar --jar jars/gips-v2.jar \
#       --problem data/dinner-small --problem data/dinner-big \
#       --iterations 3 --threads 8 --timelimit 600 --age 1 --distance 1
#
# Ergebnisse: <out>/<jar-name>/<problem-name>/rep_<n>/
#

SCRIPT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
WORKER="$SCRIPT_DIR/run-gips-job.sh"
TSP="${TSP:-tsp}"

usage() {
    cat <<EOF
Verwendung: $0 --jar <jar> [--jar <jar> ...] (--problem <dir> ... | --problems-from <dir>)
              --threads <n> --timelimit <sek> --age <x> --distance <x> [Optionen]

Pflicht:
  --jar <datei>          JAR-Datei (mehrfach angebbar)
  --problem <ordner>     Problem-Ordner mit den drei CSV-Dateien (mehrfach angebbar)
  --problems-from <ord>  alle Unterordner von <ord>, die die CSV-Dateien enthalten
  --threads <n>          Gurobi-Threads
  --timelimit <sek>      Gurobi-Zeitlimit pro Lauf in Sekunden
  --age <x>              Age-Multiplier
  --distance <x>         Distance-Multiplier

Optional:
  --iterations <n>       Wiederholungen pro JAR/Problem (Standard: 1)
  --out <ordner>         Ausgabe-Wurzelordner (Standard: ./output)
  --xmx <größe>          Java-Heap (Standard: 16g)
  --timeout <sek>        hartes Limit pro Java-Prozess (Standard: 0 = keins)
  --env <datei>          Gurobi-Umgebung (Standard: <skriptordner>/env.sh)
  --slots <n>            parallele tsp-Jobs (Standard: tsp-Einstellung, normalerweise 1)
  --gurobi-param <N=W>   Gurobi-Parameter, z. B. NoRelHeurWork=20 (mehrfach angebbar)
  --dry-run              Jobs nur anzeigen, nicht einreihen
  -h, --help             diese Hilfe
EOF
}

die() { echo "Fehler: $*" >&2; exit 1; }

jars=()
problems=()
iterations=1
threads=""
timelimit=""
age=""
distance=""
out="./output"
xmx="16g"
global_timeout=0
env_file="$SCRIPT_DIR/env.sh"
slots=""
gparams=()
dry_run=0

while [ $# -gt 0 ]; do
    case "$1" in
        -h|--help|--dry-run) ;;
        *) [ $# -ge 2 ] || die "Option $1 braucht einen Wert." ;;
    esac
    case "$1" in
        --jar)           jars+=("$2"); shift 2 ;;
        --problem)       problems+=("$2"); shift 2 ;;
        --problems-from)
            [ -d "$2" ] || die "--problems-from: '$2' ist kein Ordner."
            for d in "$2"/*/; do
                [ -f "${d}inputCsvTeams.csv" ] && problems+=("${d%/}")
            done
            shift 2 ;;
        --iterations)    iterations="$2"; shift 2 ;;
        --threads)       threads="$2"; shift 2 ;;
        --timelimit)     timelimit="$2"; shift 2 ;;
        --age)           age="$2"; shift 2 ;;
        --distance)      distance="$2"; shift 2 ;;
        --out)           out="$2"; shift 2 ;;
        --xmx)           xmx="$2"; shift 2 ;;
        --timeout)       global_timeout="$2"; shift 2 ;;
        --env)           env_file="$2"; shift 2 ;;
        --slots)         slots="$2"; shift 2 ;;
        --gurobi-param)  gparams+=("$2"); shift 2 ;;
        --dry-run)       dry_run=1; shift ;;
        -h|--help)       usage; exit 0 ;;
        *)               echo "Unbekannte Option: $1" >&2; usage; exit 1 ;;
    esac
done

# --- Eingaben prüfen -------------------------------------------------------
[ ${#jars[@]} -gt 0 ]     || die "Mindestens eine --jar angeben."
[ ${#problems[@]} -gt 0 ] || die "Mindestens ein --problem (oder --problems-from) angeben."
[ -n "$threads" ]   || die "--threads fehlt."
[ -n "$timelimit" ] || die "--timelimit fehlt."
[ -n "$age" ]       || die "--age fehlt."
[ -n "$distance" ]  || die "--distance fehlt."

int_re='^[0-9]+$'
[[ $iterations =~ $int_re ]] && [ "$iterations" -ge 1 ] || die "--iterations muss eine ganze Zahl >= 1 sein."
[[ $global_timeout =~ $int_re ]] || die "--timeout muss eine ganze Zahl >= 0 sein."
[ -z "$slots" ] || [[ $slots =~ $int_re ]] || die "--slots muss eine ganze Zahl sein."

# Gurobi-Parameter prüfen und zu "A=1;B=2" zusammenfassen ("none" = keine)
gparam_str="none"
if [ ${#gparams[@]} -gt 0 ]; then
    for gp in "${gparams[@]}"; do
        [[ $gp =~ ^[A-Za-z][A-Za-z0-9_]*=[^=\;[:space:]]+$ ]] || die "--gurobi-param '$gp': erwartet NAME=WERT (z. B. NoRelHeurWork=20)."
    done
    gparam_str=$(IFS=';'; echo "${gparams[*]}")
fi

[ -x "$WORKER" ] || die "Worker '$WORKER' nicht gefunden oder nicht ausführbar (chmod +x)."
[ -f "$env_file" ] || die "env-Datei '$env_file' nicht gefunden."
env_file=$(realpath "$env_file")

if [ $dry_run -eq 0 ]; then
    command -v "$TSP" >/dev/null || die "'$TSP' nicht gefunden (Paket task-spooler installieren)."
fi

jar_abs=()
for j in "${jars[@]}"; do
    [ -f "$j" ] || die "JAR '$j' existiert nicht."
    jar_abs+=("$(realpath "$j")")
done

prob_abs=()
for p in "${problems[@]}"; do
    for f in inputCsvTeams.csv inputCsvWayMatrix.csv distanceToParty.csv; do
        [ -f "$p/$f" ] || die "Problem '$p': Datei $f fehlt."
    done
    prob_abs+=("$(realpath "$p")")
done

out=$(realpath -m "$out")

# --- Einreihen -------------------------------------------------------------
if [ -n "$slots" ] && [ $dry_run -eq 0 ]; then
    "$TSP" -S "$slots" || die "tsp -S $slots fehlgeschlagen."
fi

echo "#"
echo "# JARs: ${#jar_abs[@]}, Probleme: ${#prob_abs[@]}, Wiederholungen: $iterations"
echo "# Ausgabe: $out"
echo "# Gurobi-Parameter: $gparam_str"
echo "#"

queued=0
skipped=0

# Wiederholungen außen: so liegen früh Ergebnisse für alle JAR/Problem-Kombinationen vor.
for ((r = 1; r <= iterations; r++)); do
    for jar in "${jar_abs[@]}"; do
        jar_name=$(basename "$jar" .jar)
        for prob in "${prob_abs[@]}"; do
            prob_name=$(basename "$prob")
            run_dir="$out/$jar_name/$prob_name/rep_$r"
            label="$jar_name/$prob_name/rep$r"

            if [ -e "$run_dir" ]; then
                echo "# Überspringe (Ordner existiert bereits): $run_dir"
                skipped=$((skipped + 1))
                continue
            fi

            cmd=("$TSP" -L "$label" "$WORKER" "$jar" "$prob" "$run_dir"
                 "$threads" "$timelimit" "$age" "$distance" "$xmx" "$global_timeout" "$env_file" "$gparam_str")

            if [ $dry_run -eq 1 ]; then
                printf '%q ' "${cmd[@]}"; echo
            else
                id=$("${cmd[@]}") || die "Einreihen von '$label' fehlgeschlagen."
                echo "# Job $id: $label"
            fi
            queued=$((queued + 1))
        done
    done
done

echo "#"
echo "# Fertig: $queued Job(s) eingereiht, $skipped übersprungen."
echo "# Status: tsp -l   |   Ausgabe: tsp -c <id>   |   Entfernen: tsp -r <id>"
echo "#"
