/*
 * Name: Evans Otoo
 * Student ID: 22470962
 * Course: DCIT 201 - Assignment 1 (Question 2:Inheritance)
 */
public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Trotro("GR-1234-24", 15, 3.00, "Madina - Circle"),
            new Taxi("GT-5678-23", 10.00, true),
            new IntercityBus("AS-2468-22", 45, 40.00, "STC"),
            new VipBus("GW-1357-25", 30, 60.00, "VIP", true)
        };

        for (Vehicle v : vehicles) {
            System.out.println(v.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n", v.calculateFare(20));
        }
    }
}