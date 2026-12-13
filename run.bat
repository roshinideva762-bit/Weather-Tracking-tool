@echo off
echo Compiling Weather Tracking Tool...
javac WeatherTrackingTool.java
if errorlevel 1 (
    echo Compilation failed. Please check that JDK 11 or later is installed.
    pause
    exit /b 1
)
echo Starting Weather Tracking Tool...
java WeatherTrackingTool
pause
