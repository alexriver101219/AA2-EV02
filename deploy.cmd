@echo off
setlocal

set SRC=src
set OUT=Web\WEB-INF\classes
set LIB=Web\WEB-INF\lib
set BUILD_LIB=build-lib
set DIST=dist
set WARNAME=AA2EV02.war

if not exist "%OUT%" mkdir "%OUT%"
if not exist "%DIST%" mkdir "%DIST%"
if not exist "%BUILD_LIB%" mkdir "%BUILD_LIB%"
if exist "Web\WEB-INF\clases" rmdir /s /q "Web\WEB-INF\clases"

echo Compiling Java sources...
javac -d "%OUT%" -cp "%BUILD_LIB%\servlet-api.jar" %SRC%\co\empresa\controller\*.java %SRC%\co\empresa\dao\*.java %SRC%\co\empresa\model\*.java %SRC%\co\empresa\util\*.java
if errorlevel 1 (
  echo Compilation failed.
  exit /b 1
)

echo Creating WAR package...
if exist "%DIST%\%WARNAME%" del "%DIST%\%WARNAME%"
jar cf "%DIST%\%WARNAME%" -C Web .
if errorlevel 1 (
  echo WAR packaging failed.
  exit /b 1
)

echo Deployment package created: %DIST%\%WARNAME%
exit /b 0
