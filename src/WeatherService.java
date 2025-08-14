import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import com.google.gson.*;

public class WeatherService {
    private static final String API_KEY = "a8e5d564e3085300d41dda95afe3dfa5"; // Replace with your API key
    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s&units=metric";

    public static WeatherData getWeather(String city) throws IOException, InterruptedException {
        String urlString = String.format(BASE_URL, city, API_KEY);

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlString))
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        JsonObject obj = JsonParser.parseString(response.body()).getAsJsonObject();
        double temp = obj.getAsJsonObject("main").get("temp").getAsDouble();
        int humidity = obj.getAsJsonObject("main").get("humidity").getAsInt();
        String desc = obj.getAsJsonArray("weather")
                         .get(0).getAsJsonObject()
                         .get("description").getAsString();

        return new WeatherData(city, temp, humidity, desc);
    }
}
