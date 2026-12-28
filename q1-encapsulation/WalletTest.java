// Name: Yasmin Jaafar
// Student ID: 22433093 
// Question 1: Encapsulation


public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet wallet1 = new MoMoWallet("Yasmin", "0241234567", "1234");
        MoMoWallet wallet2 = new MoMoWallet("Sara", "0551234567", "5678");
        MoMoWallet wallet3 = new MoMoWallet("Amina", "0201234567", "2222");
        wallet3.deposit(6000);

        System.out.println("Valid deposit:" + wallet1.deposit(1000));
        System.out.println("Invalid deposit:" + wallet1.deposit(-50));
        System.out.println("Daily limit violation:" + wallet3.withdraw(5001, "2222"));

        System.out.println("Withdrawal with wrong PIN:" + wallet1.withdraw(100, "9999"));
        System.out.println("Successful withdrawal:" + wallet1.withdraw(100, "1234"));
        System.out.println("Withdrawal larger than balance:" + wallet1.withdraw(2000, "1234"));
        System.out.println("Transfer to wallet2:" + wallet1.transfer(wallet2, 200, "1234"));

        // 100 withdrawn earlier + 200 transferred = 300.
        System.out.println("Withdrawal that breaks daily limit:" + wallet1.withdraw(6000, "1234"));

        System.out.println("PIN change:" + wallet1.changePin("1234", "4321"));

        try {
            new MoMoWallet("Invalid User", "12345", "1111"); 
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught:" + e.getMessage());
        }
        System.out.println("\nWallets at the end:");
        System.out.println(wallet1);
        System.out.println(wallet2);

        try {
            new MoMoWallet("Invalid User", "0241234567", "12"); 
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught:" + e.getMessage());
        }
         System.out.println("Wallet 1 transaction count:" + wallet1.getTransactionCount());
         System.out.println("Wallet 2 transaction count:" + wallet2.getTransactionCount());
    }
        
} 
