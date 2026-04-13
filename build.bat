@echo off
echo Setting Java 17 for this project...
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

echo Building project...
mvn clean install

pause