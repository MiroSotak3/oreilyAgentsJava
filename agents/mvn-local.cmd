@echo off
setlocal

set "JAVA_HOME=C:\Program Files\Eclipse Adoptium\jdk-25.0.3.9-hotspot"
if not exist "%JAVA_HOME%\bin\java.exe" (
  echo ERROR: Project JDK not found at "%JAVA_HOME%".
  exit /b 1
)

set "PATH=%JAVA_HOME%\bin;%PATH%"
mvn %*
exit /b %ERRORLEVEL%
