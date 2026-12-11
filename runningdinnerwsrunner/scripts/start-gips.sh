#!/bin/bash

#
# This script can be used to run the GIPS MWE.
#
# @author Maximilian Kratz (maximilian.kratz@es.tu-darmstadt.de)
#

# set -e

function setup {
    # Make sure that log folders exists
    mkdir -p $outputFolder

    # Extract needed XMI files
    echo "# Script info: Applying GIPS XMI workarounds."

    # Extract XMI files
    unzip -qq -o $JAR "runningdinnergipssolution/hipe/*/hipe-network.xmi"
    unzip -qq -o $JAR "runningdinnergipssolution/api/*/gips-model.xmi"
    unzip -qq -o $JAR "runningdinnergipssolution/api/ibex-patterns.xmi"
}

function run_experiment {
    # Execute the program itself and save its output to log file
    java -Xmx240g -XX:+ExitOnOutOfMemoryError -jar $JAR $ARGS

    # Move Gurobi's log file to the repetition's output folder
    mv Gurobi*.log $outputFolder

    # Move JDK's crash log file to output folder (if any)
    if [ $(ls hs_err_*.log 2>/dev/null | wc -l) -gt 0 ]; then
    		mv hs_err_*.log $outputFolder
    fi
}

function cleanup {
    rm -r ./runningdinnergipssolution
}

function run_wrap_all {
    # Run setup
    setup

    # Actual run
    export ARGS="$inputPath $gurobiThreads $gurobiTimelimit $ageMultiplier $distanceMultiplier"

    echo "# Script info: Using ARGS: $ARGS"
    run_experiment
    # Finished actual run

    # Clean up extracted files
    cleanup

    echo "# => GIPS start script done."
}

# Set env vars
source env.sh

# Arguments: for this example, we use hard-coded arguments
export inputPath=$1
export gurobiThreads=$2
export gurobiTimelimit=$3
export ageMultiplier=$4
export distanceMultiplier=$5

# Config
export JAR="gips.jar"
export outputFolder=$inputPath

# Run wrapping function
export RUN_NAME="log_${2}_${3}_${4}_${5}"
run_wrap_all 2>&1 | tee "./$outputFolder/$RUN_NAME.log"
