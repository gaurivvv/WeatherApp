import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class WeatherService {
    // ✅ Replace with your actual API key
    private static final String API_KEY = "b6907d289e10d714a6e88b30761fae22";

    public static String getWeather(String city) {
        try {
            String urlStr = "https://samples.openweathermap.org/data/2.5/weather?q=London&appid="
                    + API_KEY + "&units=metric";

            URL url = new URL(urlStr);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            int responseCode = conn.getResponseCode();

            if (responseCode == 200) { // ✅ Success
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();
                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                // ✅ Parse JSON response
                JsonObject jsonObject = JsonParser.parseString(response.toString()).getAsJsonObject();
                String weather = jsonObject.getAsJsonArray("weather").get(0).getAsJsonObject().get("description")
                        .getAsString();
                double temp = jsonObject.getAsJsonObject("main").get("temp").getAsDouble();

                return "Weather: " + weather + "\nTemperature: " + temp + " °C";

            } else if (responseCode == 401) { // Unauthorized
                return "❌ Invalid API key. Please check your key.";
            } else if (responseCode == 404) { // City not found
                return "❌ City not found. Try again.";
            } else {
                return "❌ Error: Server returned HTTP " + responseCode;
            }

        } catch (Exception e) {
            return "❌ Exception: " + e.getMessage();
        }
    }
}
