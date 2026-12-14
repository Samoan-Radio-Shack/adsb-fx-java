@echo off
rem ============================================================
rem  Start adsb-fx (Java).
rem    run.bat              build (if needed) and run
rem    run.bat --rebuild    force a clean rebuild first
rem
rem  Maven's javafx plugin puts JavaFX on the module path, so
rem  nothing else needs installing beyond a JDK 21 and Maven.
rem ============================================================
setlocal

rem Work from this script's directory.
cd /d "%~dp0"

rem JAVA_HOME if set, else java on PATH.
if defined JAVA_HOME (
    set "JAVA=%JAVA_HOME%\bin\java.exe"
) else (
    set "JAVA=java"
)
"%JAVA%" -version >nul 2>nul
if errorlevel 1 (
    echo Error: Java not found. Install a JDK 21+ ^(https://adoptium.net^) and try again.
    exit /b 1
)

rem Prefer a Maven wrapper if the project gains one, else mvn on PATH.
if exist "mvnw.cmd" (
    set "MVN=mvnw.cmd"
) else (
    where mvn >nul 2>nul
    if errorlevel 1 (
        echo Error: Maven not found. Install Maven ^(https://maven.apache.org^) and try again.
        exit /b 1
    )
    set "MVN=mvn"
)

set "GOALS=javafx:run"
if /I "%~1"=="--rebuild" set "GOALS=clean javafx:run"

echo Starting adsb-fx... ^(the very first run downloads dependencies and can take a minute^)
call "%MVN%" --quiet %GOALS%
set "RESULT=%ERRORLEVEL%"

endlocal & exit /b %RESULT%
