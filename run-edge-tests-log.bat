@echo off
REM Batch script to run Edge tests with local msedgedriver and save output to file
REM Purpose: Run automated tests in Edge browser without WebDriverManager downloads

setlocal enabledelayedexpansion

set DRIVER_PATH=D:\Automation_Exercise_Project\drivers\msedgedriver.exe
set PROJECT_DIR=D:\Automation_Exercise_Project
set LOG_FILE=%PROJECT_DIR%\test-run.log

echo ========== EDGE TEST RUN ========== > "%LOG_FILE%"
echo Driver: %DRIVER_PATH% >> "%LOG_FILE%"
echo Project: %PROJECT_DIR% >> "%LOG_FILE%"
echo ==================================== >> "%LOG_FILE%"
echo. >> "%LOG_FILE%"

REM Check if driver exists
if not exist "%DRIVER_PATH%" (
    echo ERROR: msedgedriver.exe not found at: %DRIVER_PATH% >> "%LOG_FILE%"
    type "%LOG_FILE%"
    exit /b 1
)

echo OK: Driver found >> "%LOG_FILE%"
cd /d "%PROJECT_DIR%"

echo. >> "%LOG_FILE%"
echo Running Maven tests in Edge browser... >> "%LOG_FILE%"
echo. >> "%LOG_FILE%"

mvn -B -Dbrowser=Edge -Dwebdriver.edge.driver="%DRIVER_PATH%" -Dheadless=true test -e >> "%LOG_FILE%" 2>&1

echo. >> "%LOG_FILE%"
echo ========== TEST RUN COMPLETE ========== >> "%LOG_FILE%"

REM Display log file
type "%LOG_FILE%"

endlocal


