@echo off
REM Batch script to run Edge tests with local msedgedriver
REM Purpose: Run automated tests in Edge browser without WebDriverManager downloads

setlocal enabledelayedexpansion

set DRIVER_PATH=D:\Automation_Exercise_Project\drivers\msedgedriver.exe
set PROJECT_DIR=D:\Automation_Exercise_Project

echo ========== EDGE TEST RUN ==========
echo Driver: %DRIVER_PATH%
echo Project: %PROJECT_DIR%
echo ===================================

REM Check if driver exists
if not exist "%DRIVER_PATH%" (
    echo ERROR: msedgedriver.exe not found at: %DRIVER_PATH%
    exit /b 1
)

echo OK: Driver found
cd /d "%PROJECT_DIR%"

echo.
echo Running Maven tests in Edge browser...
echo.

mvn -B -Dbrowser=Edge -Dwebdriver.edge.driver="%DRIVER_PATH%" -Dheadless=true test -e

echo.
echo ========== TEST RUN COMPLETE ==========

endlocal

