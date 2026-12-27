// Name: Brendan Agyeman Dapaah | Student ID: 22446248 | Question: 1
public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        System.out.println("Valid deposit: " + ama.deposit(8000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Wrong PIN withdraw: " + ama.withdraw(200.0, "9999"));
        System.out.println("Valid withdraw (500): " + ama.withdraw(500.0, "1234"));
        System.out.println("Transfer to Kwame (1000): " + ama.transfer(kwame, 1000.0, "1234"));
        System.out.println("Withdraw > balance: " + kwame.withdraw(5000.0, "4321"));
        System.out.println("Break daily limit (4600): " + ama.withdraw(4600.0, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10.0, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10.0, "1234"));
        System.out.println("Change PIN (wrong old): " + ama.changePin("0000", "5555"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "2468"));
        System.out.println("Change PIN (invalid new): " + ama.changePin("2468", "12a"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0201112233", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid PIN: " + e.getMessage());
        }

        System.out.println(ama + " | txns=" + ama.getTransactionCount());
        System.out.println(kwame + " | txns=" + kwame.getTransactionCount());
    }
}