package m1;

public class WalletTest {
    public static void main(String[] args) {
        Wallet wallet = new Wallet(1, 100);
        wallet.credit(50);
        wallet.debit(30);

        try {
            wallet.debit(1000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        try {
            wallet.credit(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }

        System.out.println("Final balance: " + wallet.getBalance());
        System.out.println("History: " + wallet.getHistory());
    }
}
