public class WeatherInfo {
    // These variables store the weather data that the user enters

    private double temperature;
    private double humidity;
    private double rainfall;
    private double windSpeed;
    private int aqi;

   // Constructor: used to create a new weather data object with the values entered.

    public WeatherInfo(double temperature, double humidity, double rainfall,
                       double windSpeed, int aqi) {

        this.temperature = temperature;
        this.humidity = humidity;
        this.rainfall = rainfall;
        this.windSpeed = windSpeed;
        this.aqi = aqi;
    }
    // Getter methods so other classes can read the values.
    public double getTemperature() { return temperature; }
    public double getHumidity() { return humidity; }
    public double getRainfall() { return rainfall; }
    public double getWindSpeed() { return windSpeed; }
    public int getAqi() { return aqi; }

// nice format
    @Override
    public String toString() {
        return "Temperature: " + temperature + " °C\n"
                + "Humidity: " + humidity + " %\n"
                + "Rainfall: " + rainfall + " mm\n"
                + "Wind Speed: " + windSpeed + " km/h\n"
                + "AQI: " + aqi;
    }
}
