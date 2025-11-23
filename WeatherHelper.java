public class WeatherHelper {
    // Calculates the climate risk score based on the weather data

    public int getRiskScore(WeatherInfo w) {
        int score = 0;

        // Temperature
        if (w.getTemperature() >= 40) score += 25;
        else if (w.getTemperature() >= 35) score += 20;
        else if (w.getTemperature() >= 30) score += 10;

        // Humidity
        if (w.getHumidity() >= 90) score += 20;
        else if (w.getHumidity() >= 70) score += 10;

        // Rainfall
        if (w.getRainfall() >= 100) score += 25;
        else if (w.getRainfall() >= 50) score += 15;

        // Wind Speed
        if (w.getWindSpeed() >= 60) score += 20;
        else if (w.getWindSpeed() >= 40) score += 10;

        // AQI
        if (w.getAqi() >= 200) score += 25;
        else if (w.getAqi() >= 150) score += 15;
        else if (w.getAqi() >= 100) score += 10;

        return score;
    }

    public String getRiskLevel(int score) {
        if (score >= 80) return "EXTREME";
        if (score >= 60) return "HIGH";
        if (score >= 40) return "MODERATE";
        return "LOW";
    }

    public String[] getSafetyTips(String level) {

        switch (level) {
            case "EXTREME":
                return new String[]{
                        "Avoid going outside unless necessary.",
                        "Stay hydrated.",
                        "Prepare an emergency kit.",
                        "Monitor weather alerts."
                };

            case "HIGH":
                return new String[]{
                        "Limit outdoor activities.",
                        "Wear masks if AQI is bad.",
                        "Stay updated with weather changes."
                };

            case "MODERATE":
                return new String[]{
                        "Check weather updates.",
                        "Carry water if it's hot."
                };
        }

        return new String[]{
                "Conditions are safe.",
                "Continue eco-friendly habits."
        };
    }

    public String[] getSdgTips() {
        return new String[]{
                "Reduce electricity usage.",
                "Use public transportation.",
                "Recycle materials.",
                "Avoid single-use plastics.",
                "Plant trees or indoor plants."
        };
    }
}

