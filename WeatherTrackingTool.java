import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Weather Tracking Tool using Java Swing and Open-Meteo.
 * Requires JDK 11 or later and an internet connection.
 */
public class WeatherTrackingTool extends JFrame {
    private final JTextField cityField = new JTextField("Chennai", 18);
    private final JButton searchButton = new JButton("Get Weather");

    private final JLabel cityLabel = new JLabel("Search for a city");
    private final JLabel temperatureLabel = new JLabel("-- °C");
    private final JLabel conditionLabel = new JLabel("Current conditions");
    private final JLabel feelsLikeLabel = new JLabel("--");
    private final JLabel humidityLabel = new JLabel("--");
    private final JLabel windLabel = new JLabel("--");
    private final JLabel precipitationLabel = new JLabel("--");
    private final JLabel timeLabel = new JLabel(" ");
    private final JLabel statusLabel = new JLabel("Ready");

    private final HttpClient httpClient = HttpClient.newBuilder()
            .connectTimeout(Duration.ofSeconds(15))
            .build();

    private final Color navy = new Color(22, 43, 68);
    private final Color blue = new Color(27, 119, 166);
    private final Color paleBlue = new Color(235, 246, 250);

    public WeatherTrackingTool() {
        setTitle("Weather Tracking Tool");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(720, 550);
        setMinimumSize(new Dimension(600, 480));
        setLocationRelativeTo(null);
        buildInterface();
    }

    private void buildInterface() {
        JPanel root = new JPanel(new BorderLayout(0, 18));
        root.setBackground(new Color(245, 248, 251));
        root.setBorder(new EmptyBorder(22, 26, 18, 26));
        setContentPane(root);

        JLabel heading = new JLabel("Weather Tracking Tool");
        heading.setFont(new Font("SansSerif", Font.BOLD, 27));
        heading.setForeground(navy);

        JLabel subtitle = new JLabel(
                "Live weather information for cities around the world");
        subtitle.setFont(new Font("SansSerif", Font.PLAIN, 13));
        subtitle.setForeground(new Color(100, 116, 132));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
        titlePanel.add(heading);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 12));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 233, 240)),
                new EmptyBorder(5, 12, 5, 12)));

        JLabel cityPrompt = new JLabel("Enter city:");
        cityPrompt.setFont(new Font("SansSerif", Font.BOLD, 13));
        cityField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        cityField.setPreferredSize(new Dimension(230, 36));

        searchButton.setFont(new Font("SansSerif", Font.BOLD, 13));
        searchButton.setForeground(Color.WHITE);
        searchButton.setBackground(blue);
        searchButton.setFocusPainted(false);
        searchButton.setBorder(new EmptyBorder(10, 18, 10, 18));
        searchButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        searchPanel.add(cityPrompt);
        searchPanel.add(cityField);
        searchPanel.add(searchButton);

        JPanel top = new JPanel(new BorderLayout(0, 14));
        top.setOpaque(false);
        top.add(titlePanel, BorderLayout.NORTH);
        top.add(searchPanel, BorderLayout.SOUTH);
        root.add(top, BorderLayout.NORTH);

        JPanel weatherCard = new JPanel();
        weatherCard.setBackground(Color.WHITE);
        weatherCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(225, 233, 240)),
                new EmptyBorder(25, 28, 25, 28)));
        weatherCard.setLayout(new BoxLayout(weatherCard, BoxLayout.Y_AXIS));

        cityLabel.setFont(new Font("SansSerif", Font.BOLD, 21));
        cityLabel.setForeground(navy);
        cityLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel mainWeather = new JPanel(new BorderLayout(20, 0));
        mainWeather.setOpaque(false);
        mainWeather.setAlignmentX(Component.LEFT_ALIGNMENT);
        mainWeather.setBorder(new EmptyBorder(22, 0, 22, 0));

        temperatureLabel.setFont(new Font("SansSerif", Font.BOLD, 60));
        temperatureLabel.setForeground(blue);
        conditionLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        conditionLabel.setForeground(new Color(88, 105, 122));

        JPanel temperaturePanel = new JPanel();
        temperaturePanel.setOpaque(false);
        temperaturePanel.setLayout(new BoxLayout(temperaturePanel, BoxLayout.Y_AXIS));
        temperaturePanel.add(temperatureLabel);
        temperaturePanel.add(Box.createVerticalStrut(4));
        temperaturePanel.add(conditionLabel);
        mainWeather.add(temperaturePanel, BorderLayout.WEST);

        JLabel weatherIcon = new JLabel("☀");
        weatherIcon.setFont(new Font("SansSerif", Font.PLAIN, 74));
        weatherIcon.setForeground(new Color(238, 169, 55));
        weatherIcon.setHorizontalAlignment(SwingConstants.CENTER);
        mainWeather.add(weatherIcon, BorderLayout.EAST);

        JPanel details = new JPanel(new GridLayout(2, 2, 12, 12));
        details.setOpaque(false);
        details.setAlignmentX(Component.LEFT_ALIGNMENT);
        details.add(createDetailCard("FEELS LIKE", feelsLikeLabel));
        details.add(createDetailCard("HUMIDITY", humidityLabel));
        details.add(createDetailCard("WIND SPEED", windLabel));
        details.add(createDetailCard("PRECIPITATION", precipitationLabel));

        timeLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        timeLabel.setForeground(new Color(115, 129, 143));
        timeLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        weatherCard.add(cityLabel);
        weatherCard.add(mainWeather);
        weatherCard.add(details);
        weatherCard.add(Box.createVerticalStrut(17));
        weatherCard.add(timeLabel);

        JPanel center = new JPanel(new BorderLayout());
        center.setOpaque(false);
        center.add(weatherCard, BorderLayout.CENTER);
        root.add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        bottom.setOpaque(false);
        statusLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        statusLabel.setForeground(new Color(94, 111, 128));

        JLabel sourceLabel = new JLabel("Weather data: Open-Meteo");
        sourceLabel.setFont(new Font("SansSerif", Font.PLAIN, 11));
        sourceLabel.setForeground(new Color(130, 143, 155));
        bottom.add(statusLabel, BorderLayout.WEST);
        bottom.add(sourceLabel, BorderLayout.EAST);
        root.add(bottom, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> searchWeather());
        cityField.addActionListener(e -> searchWeather());
    }

    private JPanel createDetailCard(String title, JLabel valueLabel) {
        JPanel card = new JPanel();
        card.setBackground(paleBlue);
        card.setBorder(new EmptyBorder(13, 15, 13, 15));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 10));
        titleLabel.setForeground(new Color(102, 123, 139));

        valueLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        valueLabel.setForeground(navy);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(7));
        card.add(valueLabel);
        return card;
    }

    private void searchWeather() {
        String city = cityField.getText().trim();
        if (city.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a city name.",
                    "Missing city", JOptionPane.WARNING_MESSAGE);
            return;
        }

        searchButton.setEnabled(false);
        statusLabel.setText("Loading weather information...");
        cityLabel.setText("Searching for " + city + "...");

        SwingWorker<WeatherData, Void> worker = new SwingWorker<>() {
            @Override
            protected WeatherData doInBackground() throws Exception {
                return fetchWeather(city);
            }

            @Override
            protected void done() {
                searchButton.setEnabled(true);
                try {
                    WeatherData data = get();
                    displayWeather(data);
                    statusLabel.setText("Weather updated successfully.");
                } catch (Exception ex) {
                    Throwable cause = ex.getCause();
                    String message = cause != null ? cause.getMessage() : ex.getMessage();
                    statusLabel.setText("Could not retrieve weather.");
                    JOptionPane.showMessageDialog(WeatherTrackingTool.this,
                            message == null ? "Please try again." : message,
                            "Weather lookup failed", JOptionPane.ERROR_MESSAGE);
                }
            }
        };
        worker.execute();
    }

    private WeatherData fetchWeather(String city) throws Exception {
        String encodedCity = URLEncoder.encode(city, StandardCharsets.UTF_8);
        String geocodingUrl =
                "https://geocoding-api.open-meteo.com/v1/search?name="
                + encodedCity + "&count=1&language=en&format=json";

        String geocodingJson = sendGetRequest(geocodingUrl);
        String locationObject = firstObjectInArray(geocodingJson, "results");

        if (locationObject == null) {
            throw new Exception("City not found. Check the spelling and try again.");
        }

        String cityName = getJsonString(locationObject, "name");
        String country = getJsonString(locationObject, "country");
        String latitude = getJsonNumber(locationObject, "latitude");
        String longitude = getJsonNumber(locationObject, "longitude");

        if (latitude == null || longitude == null) {
            throw new Exception("Could not find coordinates for this city.");
        }

        String weatherUrl = "https://api.open-meteo.com/v1/forecast?latitude="
                + latitude + "&longitude=" + longitude
                + "&current=temperature_2m,relative_humidity_2m,"
                + "apparent_temperature,precipitation,weather_code,wind_speed_10m"
                + "&timezone=auto";

        String weatherJson = sendGetRequest(weatherUrl);
        String currentObject = objectAfterKey(weatherJson, "current");

        if (currentObject == null) {
            throw new Exception("Weather information is not available.");
        }

        WeatherData data = new WeatherData();
        data.city = cityName == null ? city : cityName;
        data.country = country == null ? "" : country;
        data.temperature = getJsonNumber(currentObject, "temperature_2m");
        data.feelsLike = getJsonNumber(currentObject, "apparent_temperature");
        data.humidity = getJsonNumber(currentObject, "relative_humidity_2m");
        data.wind = getJsonNumber(currentObject, "wind_speed_10m");
        data.precipitation = getJsonNumber(currentObject, "precipitation");
        data.weatherCode = getJsonNumber(currentObject, "weather_code");
        data.time = getJsonString(currentObject, "time");
        return data;
    }

    private String sendGetRequest(String url) throws Exception {
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(20))
                .header("User-Agent", "WeatherTrackingTool/1.0")
                .GET()
                .build();

        HttpResponse<String> response = httpClient.send(
                request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() < 200 || response.statusCode() >= 300) {
            throw new Exception("Weather service error (HTTP "
                    + response.statusCode() + "). Please try again later.");
        }
        return response.body();
    }

    private String firstObjectInArray(String json, String key) {
        int keyPosition = json.indexOf("\"" + key + "\"");
        if (keyPosition < 0) return null;

        int arrayStart = json.indexOf('[', keyPosition);
        if (arrayStart < 0) return null;

        int objectStart = json.indexOf('{', arrayStart);
        if (objectStart < 0) return null;

        int objectEnd = findMatchingBrace(json, objectStart);
        if (objectEnd < 0) return null;

        return json.substring(objectStart, objectEnd + 1);
    }

    private String objectAfterKey(String json, String key) {
        int keyPosition = json.indexOf("\"" + key + "\"");
        if (keyPosition < 0) return null;

        int objectStart = json.indexOf('{', keyPosition);
        if (objectStart < 0) return null;

        int objectEnd = findMatchingBrace(json, objectStart);
        if (objectEnd < 0) return null;

        return json.substring(objectStart, objectEnd + 1);
    }

    private int findMatchingBrace(String json, int start) {
        int depth = 0;
        boolean inString = false;
        boolean escaped = false;

        for (int i = start; i < json.length(); i++) {
            char ch = json.charAt(i);

            if (inString) {
                if (escaped) {
                    escaped = false;
                } else if (ch == '\\') {
                    escaped = true;
                } else if (ch == '"') {
                    inString = false;
                }
            } else {
                if (ch == '"') {
                    inString = true;
                } else if (ch == '{') {
                    depth++;
                } else if (ch == '}') {
                    depth--;
                    if (depth == 0) return i;
                }
            }
        }
        return -1;
    }

    private String getJsonString(String json, String key) {
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(key)
                + "\"\\s*:\\s*\"([^\"]*)\"");
        Matcher matcher = pattern.matcher(json);
        return matcher.find() ? matcher.group(1) : null;
    }

    private String getJsonNumber(String json, String key) {
        Pattern pattern = Pattern.compile("\"" + Pattern.quote(key)
                + "\"\\s*:\\s*(-?\\d+(?:\\.\\d+)?)");
        Matcher matcher = pattern.matcher(json);
        return matcher.find() ? matcher.group(1) : null;
    }

    private void displayWeather(WeatherData data) {
        cityLabel.setText(data.city
                + (data.country.isEmpty() ? "" : ", " + data.country));
        temperatureLabel.setText(valueOrDash(data.temperature) + " °C");
        conditionLabel.setText(describeWeather(data.weatherCode));
        feelsLikeLabel.setText(valueOrDash(data.feelsLike) + " °C");
        humidityLabel.setText(valueOrDash(data.humidity) + " %");
        windLabel.setText(valueOrDash(data.wind) + " km/h");
        precipitationLabel.setText(valueOrDash(data.precipitation) + " mm");
        timeLabel.setText(data.time == null ? "" : "Local observation time: " + data.time);
    }

    private String valueOrDash(String value) {
        return value == null ? "--" : value;
    }

    private String describeWeather(String codeText) {
        if (codeText == null) return "Weather conditions unavailable";

        int code;
        try {
            code = Integer.parseInt(codeText);
        } catch (NumberFormatException e) {
            return "Weather conditions";
        }

        if (code == 0) return "Clear sky";
        if (code == 1) return "Mainly clear";
        if (code == 2) return "Partly cloudy";
        if (code == 3) return "Overcast";
        if (code == 45 || code == 48) return "Fog";
        if (code >= 51 && code <= 57) return "Drizzle";
        if (code >= 61 && code <= 67) return "Rain";
        if (code >= 71 && code <= 77) return "Snow";
        if (code >= 80 && code <= 82) return "Rain showers";
        if (code == 85 || code == 86) return "Snow showers";
        if (code >= 95) return "Thunderstorm";
        return "Variable conditions";
    }

    private static class WeatherData {
        String city;
        String country;
        String temperature;
        String feelsLike;
        String humidity;
        String wind;
        String precipitation;
        String weatherCode;
        String time;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Use default Swing look and feel.
            }

            WeatherTrackingTool app = new WeatherTrackingTool();
            app.setVisible(true);
            app.searchWeather();
        });
    }
}
