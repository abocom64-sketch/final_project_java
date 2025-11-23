import java.util.Scanner;

public class WeatherApp {

    private static Scanner scan = new Scanner(System.in);
    // Helper class to calculate risk and provide tips
    private static WeatherHelper helper = new WeatherHelper();

    // Stores the weather data entered by the user
    private static WeatherInfo weather = null;

    public static void main(String[] args) {

        while (true) {
            showMenu();
            String choice = scan.nextLine();
    // Handle menu options
            switch (choice) {
                case "1": inputWeather(); break;
                case "2": showReport(); break;
                case "3": showTips(); break;
                case "4": showSdgInfo(); break;
                case "5": loadExample(); break;
                case "0":
                    System.out.println("Exiting program...");
                    return;
                default:
                    System.out.println("Invalid option. Try again.");
            }

            System.out.println();
        }
    }
    // Displays the menu options to the user
    private static void showMenu() {
        System.out.println("=== Weather Risk System ===");
        System.out.println("1) Enter Weather Data");
        System.out.println("2) View Risk Report");
        System.out.println("3) Safety Tips");
        System.out.println("4) SDG 13 Information");
        System.out.println("5) Load Example Data");
        System.out.println("0) Exit");
        System.out.print("Choose: ");
    }
    // Reads weather data from the user
    private static void inputWeather() {
        try {
            System.out.print("Temperature: ");
            double t = Double.parseDouble(scan.nextLine());

            System.out.print("Humidity: ");
            double h = Double.parseDouble(scan.nextLine());

            System.out.print("Rainfall: ");
            double r = Double.parseDouble(scan.nextLine());

            System.out.print("Wind Speed: ");
            double w = Double.parseDouble(scan.nextLine());

            System.out.print("AQI: ");
            int a = Integer.parseInt(scan.nextLine());

            weather = new WeatherInfo(t, h, r, w, a);
            System.out.println("Data saved.");

        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }
    // Helper method to ensure user entered data first
    private static boolean checkData() {
        if (weather == null)  {
            System.out.println("\n----------------------------------------");
            System.out.println("  No weather data found!");
            System.out.println("Please enter weather data first (Option 1).");
            System.out.println("----------------------------------------\n");
            return false;
        }
        return true;
    }


    // Displays the weather report with score and risk level
    private static void showReport() {
        if (weather == null) {
            if (!checkData()) return;
        }

        int score = helper.getRiskScore(weather);
        String level = helper.getRiskLevel(score);

        System.out.println("\n=== Weather Report ===");
        System.out.println(weather);
        System.out.println("Risk Score: " + score);
        System.out.println("Risk Level: " + level);

        // Ask user if they want to calculate again
        System.out.print("\nDo you want to calculate again? (yes/no): ");
        String again = scan.nextLine();

        if (again.equalsIgnoreCase("no")) {
            System.out.println("Exiting program...");
            System.exit(0);
        }
    }
    // Shows safety tips based on risk leve
     private static void showTips() {
        if (weather == null) {
            if (!checkData()) return;
        }

        int score = helper.getRiskScore(weather);
        String level = helper.getRiskLevel(score);
        String[] tips = helper.getSafetyTips(level);

        System.out.println("\n=== Safety Tips ===");
        for (String t : tips) System.out.println("- " + t);
    }
    // Displays SDG 13 information
    private static void showSdgInfo() {
        System.out.println("\n=== SDG 13 Tips ===");
        for (String t : helper.getSdgTips()) System.out.println("- " + t);
    }
    // Loads sample data for testing
    private static void loadExample() {
        weather = new WeatherInfo(36, 75, 60, 40, 150);
        System.out.println("Example data loaded.");
    }
}

