@echo off
setlocal

set SRC=src
set OUT=Web\WEB-INF\classes
set LIB=Web\WEB-INF\lib
set BUILD_LIB=build-lib

if not exist "%OUT%" mkdir "%OUT%"
if not exist "%BUILD_LIB%" mkdir "%BUILD_LIB%"
if exist "Web\WEB-INF\clases" rmdir /s /q "Web\WEB-INF\clases"

javac -d "%OUT%" -cp "%BUILD_LIB%\servlet-api.jar" %SRC%\co\empresa\controller\*.java %SRC%\co\empresa\dao\*.java %SRC%\co\empresa\model\*.java %SRC%\co\empresa\util\*.java
if errorlevel 1 (
  echo Compilation failed.
  exit /b 1
)
echo Compilation succeeded.
exit /b 0
