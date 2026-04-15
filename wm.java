import java.util.Scanner;

// WeatherData class - stores temperature and humidity
class WeatherData {

    // Private variables - encapsulation
    private double temperature;
    private double humidity;

    // Constructor to initialize values
    public WeatherData(double temperature, double humidity) {
        this.temperature = temperature;
        this.humidity = humidity;
    }

    // Method to check weather conditions and return alert
    public String checkAlert() {
        String alert = "";

        // Check temperature conditions
        if (temperature > 40) {
            alert += "High Temperature Alert! ";
        } else if (temperature < 10) {
            alert += "Low Temperature Alert! ";
        }

        // Check humidity conditions
        if (humidity > 80) {
            alert += "High Humidity Alert!";
        }

        // If no alert then weather is normal
        if (alert.isEmpty()) {
            alert = "Weather is Normal";
        }

        return alert;
    }

    // Method to display the weather report
    public void displayReport() {
        System.out.println("\n===== Weather Report =====");
        System.out.println("Temperature : " + temperature + " C");
        System.out.println("Humidity    : " + humidity + " %");
        System.out.println("Alert       : " + checkAlert());
        System.out.println("==========================\n");
    }
}

public class WeatherApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Temperature: ");
        double temp = sc.nextDouble();

        System.out.print("Enter Humidity: ");
        double hum = sc.nextDouble();

        // Create object of WeatherData
        WeatherData wd = new WeatherData(temp, hum);

        // Call displayReport method
        wd.displayReport();

        sc.close();
    }
}
