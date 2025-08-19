#!/bin/bash

# Exit on error
set -e

# Name of main class
MAIN_CLASS="Main"
CLASS_PATH=src/main/java

javac $CLASS_PATH/*.java

echo "Compilation complete."

echo "Starting Minesweeper..."
java -cp $CLASS_PATH $MAIN_CLASS
