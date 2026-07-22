@echo off
echo Compiling Number Guessing Game...
if not exist bin mkdir bin
javac -d bin -sourcepath src src/Main.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b %errorlevel%
)
echo Running...
java -cp bin Main %*
