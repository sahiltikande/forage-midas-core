@ECHO OFF
SETLOCAL ENABLEDELAYEDEXPANSION

REM Determine project base directory
SET "BASEDIR=%~dp0"
IF "%BASEDIR:~-1%"=="\" SET "BASEDIR=%BASEDIR:~0,-1%"

REM Wrapper jar path
SET "WRAPPER_JAR=%BASEDIR%\.mvn\wrapper\maven-wrapper.jar"

REM Download wrapper jar if missing
IF NOT EXIST "%WRAPPER_JAR%" (
  powershell -NoProfile -ExecutionPolicy Bypass -Command ^
    "Try { New-Item -Force -ItemType Directory -Path '%BASEDIR%\.mvn\wrapper' | Out-Null; " ^
    "$u='https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar'; " ^
    "Invoke-WebRequest -UseBasicParsing -Uri $u -OutFile '%WRAPPER_JAR%' } Catch { Write-Error $_; Exit 1 }"
  IF ERRORLEVEL 1 (
    ECHO Failed to download maven-wrapper.jar
    EXIT /B 1
  )
)

SET "JAVA_EXE=java"
"%JAVA_EXE%" %MAVEN_OPTS% -Dmaven.multiModuleProjectDirectory="%BASEDIR%" -cp "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*
EXIT /B %ERRORLEVEL%
