// Name: Brendan Agyeman Dapaah | Student ID: 22446248 | Question: Q2
import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
                new Trotro("GR-1234-24", 15, 3.0, "Legon - Circle"),
                new Taxi("GW-4410-23", 5.0, true),
                new IntercityBus("GT-8821-22", 45, 20.0, "STC"),
                new VipBus("GE-9001-25", 32, 25.0, "VIP Jeoun", true)
        };

        for (Vehicle v : fleet) {
            System.out.printf(Locale.US, "%s | 20km Fare: GHS %.2f%n", v.getDetails(), v.calculateFare(20.0));
        }
    }
}