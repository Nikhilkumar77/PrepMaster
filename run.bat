@echo off
echo Setting Java 17 for this project...
set JAVA_HOME=C:\Program Files\Java\jdk-17
set PATH=%JAVA_HOME%\bin;%PATH%

echo Starting application...
echo Open browser to: http://localhost:8080
mvn spring-boot:run