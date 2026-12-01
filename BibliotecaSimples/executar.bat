@echo off
setlocal
chcp 65001 >nul
cd /d "%~dp0"
where javac >nul 2>&1
if errorlevel 1 (
  echo Instale o JDK 8 ou superior e inclua a pasta bin no PATH.
  pause
  exit /b 1
)
if not exist build\classes mkdir build\classes
javac -encoding UTF-8 -d build\classes src\biblioteca\*.java
if errorlevel 1 (
  pause
  exit /b 1
)
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp build\classes biblioteca.Main
pause
