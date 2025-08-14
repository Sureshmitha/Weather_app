public class WeatherData {
    public String city;
    public double temperature;
    public int humidity;
    public String description;

    public WeatherData(String city, double temperature, int humidity, String description) {
        this.city = city;
        this.temperature = temperature;
        this.humidity = humidity;
        this.description = description;
    }
}