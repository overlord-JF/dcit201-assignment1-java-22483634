// Name: Emmanuel John Quainoo | Student ID: 22483634 | Question 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kojo = new MoMoWallet("Kojo Asare", "0559876543", "5678");

        System.out.println("=== QUESTION 1: ENCAPSULATION TEST ===");
        System.out.println("Valid deposit of GHS 4000: " + ama.deposit(7000));
        System.out.println("Invalid deposit of GHS 0: " + ama.deposit(0));
        System.out.println("Withdrawal with wrong PIN: " + ama.withdraw(500, "9999"));
        System.out.println("Successful withdrawal of GHS 1000: " + ama.withdraw(1000, "1234"));
        System.out.println("Transfer of GHS 500 to Kojo: " + ama.transfer(kojo, 500, "1234"));
        System.out.println("Withdrawal larger than balance: " + ama.withdraw(6000, "1234"));

     
        System.out.println("Withdrawal that breaks daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN from 1234 to 4321: " + ama.changePin("1234", "4321"));
        System.out.println("Try old PIN after change: " + ama.withdraw(100, "1234"));
        System.out.println("Try new PIN after change: " + ama.withdraw(100, "4321"));

        try {
            new MoMoWallet("Invalid User", "241234567", "1111");
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid phone number caught: " + ex.getMessage());
        }

        System.out.println("\nFinal wallets:");
        System.out.println(ama);
        System.out.println(kojo);
        System.out.println("Ama transactions: " + ama.getTransactionCount());
        System.out.println("Kojo transactions: " + kojo.getTransactionCount());
    }
}
