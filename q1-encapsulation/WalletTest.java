/*
 * Name: Evans Otoo
 * Student ID: 22470962
 * Course: DCIT 201 - Assignment 1 (Question 1: Encapsulation)
 */

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Withdraw 100 with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 300 to Kofi: " + ama.transfer(kofi, 300, "1234"));
        System.out.println("Kofi withdraws 1000 (more than balance): " + kofi.withdraw(1000, "4321"));
        System.out.println("Ama withdraws 4500 (over daily limit): " + ama.withdraw(4500, "1234"));
        System.out.println("Change PIN: " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Bad User", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println(ama);
        System.out.println(kofi);
    }
}