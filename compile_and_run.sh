#!/bin/bash

echo "Compiling Snake and Ladder Game..."
javac *.java

if [ $? -eq 0 ]; then
    echo "✅ Compilation successful!"
    echo ""
    echo "To run the game, use:"
    echo "java SnakeAndLadderGame"
    echo ""
    echo "Or run this script with --run flag:"
    echo "./compile_and_run.sh --run"
    
    if [ "$1" = "--run" ]; then
        echo ""
        echo "Starting the game..."
        java SnakeAndLadderGame
    fi
else
    echo "❌ Compilation failed!"
    exit 1
fi

