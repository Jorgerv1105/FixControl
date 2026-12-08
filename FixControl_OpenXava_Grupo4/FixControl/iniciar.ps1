$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot
mvn -B package org.apache.maven.plugins:maven-dependency-plugin:3.8.1:build-classpath "-Dmdep.outputFile=target/classpath.txt"
if ($LASTEXITCODE -ne 0) { exit $LASTEXITCODE }
$dependencias = (Get-Content -Raw target/classpath.txt).Trim()
java -cp "target/classes;$dependencias" ec.edu.udla.fixcontrol.run.fixcontrol
exit $LASTEXITCODE
