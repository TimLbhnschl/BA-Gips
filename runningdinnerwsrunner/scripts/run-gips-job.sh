#!/bin/bash

#
# Führt GENAU EINEN GIPS-Lauf (Running Dinner) aus.
# Wird von queue-gips.sh über tsp aufgerufen.
#
# Aufruf:
#   run-gips-job.sh <jar> <dataset-dir> <run-dir> <threads> <timelimit> \
#                   <age-multiplier> <distance-multiplier> <xmx> <global-timeout> \
#                   <env-file> <gurobi-params>
#
#   global-timeout   hartes Limit für den Java-Prozess in Sekunden (0 = keins)
#   gurobi-params    "Name=Wert;Name=Wert" oder "none"; wird als gurobi.env
#                    in den Run-Ordner geschrieben (nach dem Lauf wieder gelöscht)
#
# Jeder Lauf arbeitet in seinem eigenen Ordner (CSVs, model-in/out.xmi, Logs).
#

if [ $# -ne 11 ]; then
    echo "Usage: $0 <jar> <dataset-dir> <run-dir> <threads> <timelimit> <age> <distance> <xmx> <global-timeout> <env-file> <gurobi-params>" >&2
    exit 2
fi

jar=$1
dataset=$2
run_dir=$3
threads=$4
timelimit=$5
age=$6
distance=$7
xmx=$8
global_timeout=$9
env_file=${10}
gurobi_params=${11}

mkdir -p "$run_dir"
log="$run_dir/run.log"

main() {
    echo "# Start:           $(date -Is)"
    echo "# JAR:             $jar"
    echo "# Dataset:         $dataset"
    echo "# Run-Ordner:      $run_dir"
    echo "# Threads/Limit:   $threads / ${timelimit}s"
    echo "# Age/Distance:    $age / $distance"
    echo "# Java-Heap:       $xmx"
    echo "# Globales Limit:  $global_timeout (0 = keins)"
    echo "# Gurobi-Params:   $gurobi_params"

    source "$env_file"

    # CSVs (inkl. teamCoordinates.csv) in den Run-Ordner kopieren: HeadlessRunner
    # schreibt model-in/out.xmi in den Dataset-Ordner, so überschreiben sich Läufe nicht.
    cp "$dataset"/inputCsvTeams.csv "$dataset"/inputCsvWayMatrix.csv "$dataset"/distanceToParty.csv "$dataset"/teamCoordinates.csv "$run_dir/"

    # Im Run-Ordner arbeiten: Gurobi-/JVM-Logs und gurobi.env liegen dort.
    cd "$run_dir" || return 1

    # Gurobi-Parameter: Gurobi liest "gurobi.env" aus dem aktuellen Verzeichnis.
    if [ "$gurobi_params" != "none" ]; then
        : > gurobi.env
        IFS=';' read -ra kv <<< "$gurobi_params"
        for p in "${kv[@]}"; do
            echo "${p%%=*} ${p#*=}" >> gurobi.env
        done
        echo "# Script info: gurobi.env geschrieben:"
        sed 's/^/#   /' gurobi.env
    fi

    # XMI-Workaround wie im Original
    echo "# Script info: Applying GIPS XMI workarounds."
    unzip -qq -o "$jar" \
        "runningdinnergipssolution/hipe/*/hipe-network.xmi" \
        "runningdinnergipssolution/hipe/*/hipe-patterns.xmi" \
        "runningdinnergipssolution/api/*/gips-model.xmi" \
        "runningdinnergipssolution/api/ibex-patterns.xmi" 2>/dev/null

    local cmd=(java "-Xmx$xmx" -XX:+ExitOnOutOfMemoryError -jar "$jar"
               "$run_dir" "$threads" "$timelimit" "$age" "$distance")
    if [ "$global_timeout" -gt 0 ]; then
        cmd=(timeout "$global_timeout" "${cmd[@]}")
    fi

    echo "# Script info: Running: ${cmd[*]}"
    SECONDS=0
    "${cmd[@]}"
    local rc=$?
    echo "# Script info: Java exit code: $rc, Dauer: ${SECONDS}s."

    # Aufräumen: entpackte XMI-Dateien sowie gurobi.env und gurobi.lp nicht behalten
    rm -rf "$run_dir/runningdinnergipssolution"
    rm -f "$run_dir/gurobi.env" "$run_dir/gurobi.lp"
    echo "# Ende:            $(date -Is)"
    return $rc
}

main 2>&1 | tee "$log"
exit "${PIPESTATUS[0]}"
