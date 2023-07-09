#!/bin/bash

rm -rf ./out/
mkdir out

cd src
javac -d "../out" `find . -type f -name "*.java"`
cd ..

cd out
jar -cf jpathfinder.jar ./be/
