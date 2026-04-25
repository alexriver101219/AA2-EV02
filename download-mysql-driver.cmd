@echo off
setlocal

set LIB=Web\WEB-INF\lib
if not exist "%LIB%" mkdir "%LIB%"

echo Descargando el driver MySQL JDBC...
powershell -NoProfile -Command "try { $meta = Invoke-WebRequest 'https://repo1.maven.org/maven2/mysql/mysql-connector-java/maven-metadata.xml' -UseBasicParsing; $xml = [xml]$meta.Content; $version = $xml.metadata.versioning.release; $url = \"https://repo1.maven.org/maven2/mysql/mysql-connector-java/$version/mysql-connector-java-$version.jar\"; Invoke-WebRequest -Uri $url -OutFile '%LIB%\\mysql-connector-java-$version.jar' -UseBasicParsing; Write-Output 'Downloaded: ' + $url } catch { Write-Error 'Download failed. Revisa la conexión a Internet o descarga el jar manualmente.'; exit 1 }"
if errorlevel 1 (
  echo Error descargando el driver.
  exit /b 1
)
echo Driver descargado correctamente.
exit /b 0
