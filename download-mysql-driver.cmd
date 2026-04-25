@echo off
setlocal

set LIB=Web\WEB-INF\lib
if not exist "%LIB%" mkdir "%LIB%"

echo Descargando el driver MySQL JDBC...
powershell -NoProfile -Command "try { $meta = Invoke-WebRequest 'https://repo1.maven.org/maven2/mysql/mysql-connector-java/maven-metadata.xml' -UseBasicParsing; $xml = [xml]$meta.Content; $versions = $xml.metadata.versioning.versions.version | ForEach-Object {[version]$_} | Sort-Object -Descending; $downloaded = $false; foreach ($v in $versions) { $version = $v.ToString(); $url = \"https://repo1.maven.org/maven2/mysql/mysql-connector-java/$version/mysql-connector-java-$version.jar\"; try { Invoke-WebRequest -Uri $url -OutFile "%LIB%\\mysql-connector-java-$version.jar" -UseBasicParsing -ErrorAction Stop; Write-Host "Downloaded: $url"; $downloaded = $true; break } catch { } } if (-not $downloaded) { throw 'No se encontró un jar válido para MySQL Connector/J en Maven Central.' } } catch { Write-Error 'Download failed. Revisa la conexión a Internet o descarga el jar manualmente.'; exit 1 }"
if errorlevel 1 (
  echo Error descargando el driver.
  exit /b 1
)
echo Driver descargado correctamente.
exit /b 0
