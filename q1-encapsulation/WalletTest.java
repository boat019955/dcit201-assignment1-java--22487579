// Name: Emmanuel Boateng 
// Student ID: 22487579
// Question 1: Encapsulation (test program)

public class WalletTest {

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "4321");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000 (expect true): " + ama.deposit(8000));
        System.out.println("Deposit -50 (expect false): " + ama.deposit(-50));
        System.out.println("Deposit 0 (expect false): " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 500, wrong PIN (expect false): " + ama.withdraw(500, "9999"));
        System.out.println("Withdraw 500, correct PIN (expect true): " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw 0 (expect false): " + ama.withdraw(0, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Ama sends Kofi 1000 (expect true): " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null (expect false): " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet (expect false): " + ama.transfer(ama, 100, "1234"));

        System.out.println("--- More than the balance ---");
        System.out.println("Kofi has GHS " + kofi.getBalance());
        System.out.println("Kofi withdraws 1500 (expect false): " + kofi.withdraw(1500, "4321"));

        System.out.println("--- Daily limit of GHS " + MoMoWallet.DAILY_LIMIT + " ---");
        System.out.println("Ama has GHS " + ama.getBalance() + " and has already used 1500 of her limit");
        System.out.println("Withdraw 4000 (expect false): " + ama.withdraw(4000, "1234"));
        System.out.println("Transfer 4000 (expect false): " + ama.transfer(kofi, 4000, "1234"));
        System.out.println("Withdraw 3500, exactly the limit (expect true): " + ama.withdraw(3500, "1234"));

        System.out.println("--- PIN change ---");
        System.out.println("Wrong old PIN (expect false): " + kofi.changePin("0000", "5678"));
        System.out.println("New PIN too short (expect false): " + kofi.changePin("4321", "56"));
        System.out.println("Correct change (expect true): " + kofi.changePin("4321", "5678"));
        System.out.println("Withdraw 100 with old PIN (expect false): " + kofi.withdraw(100, "4321"));
        System.out.println("Withdraw 100 with new PIN (expect true): " + kofi.withdraw(100, "5678"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
            System.out.println("Wallet was created, which is wrong");
        } catch (IllegalArgumentException e) {
            System.out.println("Bad phone number caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Yaw Owusu", "0551112222", "12a4");
            System.out.println("Wallet was created, which is wrong");
        } catch (IllegalArgumentException e) {
            System.out.println("Bad PIN caught: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(ama + ", transactions: " + ama.getTransactionCount());
        System.out.println(kofi + ", transactions: " + kofi.getTransactionCount());
    }
}
