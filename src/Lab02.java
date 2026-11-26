
public class Lab02 {

    public static void main(String[] args) {

        // Create first object
        AirPurifier a1 = new AirPurifier(
                "White", 35, 4500,
                "AP-100", "SN001",
                "25 x 25 x 50 cm",
                "CleanAir", "Auto"
        );

        // Create second object
        AirPurifier a2 = new AirPurifier(
                "Black", 25, 5000,
                "AP-200", "SN002",
                "30 x 30 x 60 cm",
                "CleanAir", "Sleep"
        );

        // Show first object
        System.out.println("First Air Purifier:");
        a1.displayInfo();

        // Test methods
        a1.turnOn();
        a1.setFanSpeed(2);
        a1.setMode("Sleep");

        System.out.println("\nAfter Changing Settings:");
        a1.displayInfo();

        // Turn off
        a1.turnOff();

        System.out.println("\nAfter Turning Off:");
        a1.displayInfo();

        // Show total objects
        System.out.println("\nClass Information:");
        AirPurifier.showTotal();
    }
}
