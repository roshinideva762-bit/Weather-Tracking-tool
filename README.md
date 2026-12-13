# Weather Tracking Tool using Java Swing

A desktop application that searches for a city and displays its current weather using the free Open-Meteo API.

## Features
- Search weather by city name.
- Display temperature and weather condition.
- Display feels-like temperature, humidity, wind speed and precipitation.
- Show the local observation time returned by the API.
- Uses SwingWorker to keep the user interface responsive during network requests.
- Shows helpful messages for invalid city names and network errors.
- No API key or external Java library is required.

## Requirements
- JDK 11 or later.
- Internet connection.

## Run on Windows
1. Extract the ZIP file.
2. Open the extracted project folder.
3. Click the File Explorer address bar, type `cmd`, and press Enter.
4. Compile the Java program:

   `javac WeatherTrackingTool.java`

5. Run it:

   `java WeatherTrackingTool`

You can also open `WeatherTrackingTool.java` in IntelliJ IDEA, Eclipse or VS Code and run its `main` method.

## API used
- Geocoding: https://geocoding-api.open-meteo.com/v1/search
- Current weather: https://api.open-meteo.com/v1/forecast

The application first looks up the city's latitude and longitude, then requests current weather information for that location.

## GitHub upload
Create a public repository named `weather-tracking-tool-java-swing`. Upload `WeatherTrackingTool.java` and `README.md`, then click **Commit changes**.

## Note
An internet connection is needed. Weather data is provided by Open-Meteo and may be unavailable if the service is down. This is a student demonstration project, not an emergency weather alert service.
