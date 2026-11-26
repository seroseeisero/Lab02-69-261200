
public class AirPurifier {

    // Variables
    String color;
    int pm2_5density;
    double price;
    String model;
    String serialNo;
    String dimension;
    String make;
    boolean isOn;
    int fanSpeed;
    String mode;

    // Class Variable
    static int totalPurifiers = 0;

    // Constructor
    public AirPurifier(String color, int pm, double price,
                       String model, String serialNo,
                       String dimension, String make, String mode) {

        this.color = color;
        this.pm2_5density = pm;
        this.price = price;
        this.model = model;
        this.serialNo = serialNo;
        this.dimension = dimension;
        this.make = make;
        this.mode = mode;

        isOn = false;
        fanSpeed = 0;

        totalPurifiers++; // Count objects
    }

    // Turn on
    void turnOn() {
        isOn = true;
    }

    // Turn off
    void turnOff() {
        isOn = false;
    }

    // Set fan speed
    void setFanSpeed(int speed) {
        fanSpeed = speed;
    }

    // Set mode
    void setMode(String newMode) {
        mode = newMode;
    }

    // Show information
    void displayInfo() {
        System.out.println("Model: " + model);
        System.out.println("Color: " + color);
        System.out.println("PM2.5: " + pm2_5density);
        System.out.println("Price: " + price);
        System.out.println("Serial No: " + serialNo);
        System.out.println("Dimension: " + dimension);
        System.out.println("Make: " + make);
        System.out.println("Power: " + isOn);
        System.out.println("Fan Speed: " + fanSpeed);
        System.out.println("Mode: " + mode);
    }

    // Class Method
    static void showTotal() {
        System.out.println("Total Purifiers: " + totalPurifiers);
    }
}
