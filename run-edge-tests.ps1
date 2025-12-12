# PowerShell script to run Edge tests with local msedgedriver
# Purpose: Run automated tests in Edge browser without WebDriverManager downloads

param(
    [string]$Browser = "Edge",
    [bool]$Headless = $true,
    [string]$DriverPath = "D:\Automation_Exercise_Project\drivers\msedgedriver.exe"
)

Write-Host "========== EDGE TEST RUN ==========" -ForegroundColor Cyan
Write-Host "Browser: $Browser"
Write-Host "Headless: $Headless"
Write-Host "Driver: $DriverPath"
Write-Host "===================================" -ForegroundColor Cyan

# Verify driver exists
if (-not (Test-Path $DriverPath)) {
    Write-Error "ERROR: msedgedriver.exe not found at: $DriverPath"
    exit 1
}

Write-Host "✓ Driver found at: $DriverPath"

# Unblock the driver (Windows security)
try {
    Unblock-File -LiteralPath $DriverPath -ErrorAction SilentlyContinue
    Write-Host "✓ Driver unblocked (if it was blocked)"
} catch {
    Write-Host "! Could not unblock driver: $_"
}

# Get driver version
try {
    $version = (Get-Item $DriverPath).VersionInfo.ProductVersion
    Write-Host "✓ Driver version: $version"
} catch {
    Write-Host "! Could not read driver version"
}

# Change to project directory
Set-Location "D:\Automation_Exercise_Project"

# Run Maven tests in batch mode (non-interactive on Windows)
Write-Host ""
Write-Host "Running Maven tests..." -ForegroundColor Yellow
Write-Host ""

# Build the Maven command using array syntax to avoid shell command issues
$mvnArgs = @(
    "-B",
    "-Dbrowser=$Browser",
    "-Dwebdriver.edge.driver=`"$DriverPath`"",
    "-Dheadless=$Headless",
    "test",
    "-e"
)

Write-Host "Running: mvn $($mvnArgs -join ' ')"
Write-Host ""

# Execute Maven directly (not via cmd.exe) to avoid command shell issues
& mvn @mvnArgs

Write-Host ""
Write-Host "========== TEST RUN COMPLETE ==========" -ForegroundColor Cyan

