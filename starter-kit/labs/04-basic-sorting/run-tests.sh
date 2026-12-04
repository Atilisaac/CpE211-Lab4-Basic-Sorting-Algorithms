#!/bin/sh
# Lab 4 - compile and run tests with assertions enabled
javac -d out src/*.java test/*.java || { echo "COMPILATION FAILED"; exit 1; }
java -ea -cp out LabTestRunner
