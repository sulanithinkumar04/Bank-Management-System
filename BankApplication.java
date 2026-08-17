
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter Bank Name: ");
        String bankName = scan.nextLine();
        System.out.println("Enter User ID: ");
        int userId = scan.nextInt();
        scan.nextLine();
        System.out.println("Enter User Name: ");
        String userName = scan.nextLine();
        System.out.println("Enter Account Number: ");
        long accountNumber = scan.nextLong();
        scan.nextLine();
        System.out.println("Enter Account Type: ");
        String accountType = scan.nextLine();
        System.out.println("Enter Balance: ");
        double balance = scan.nextDouble();

        Bank bank = new Bank(bankName, userId, userName, accountNumber, accountType, balance);

        bank.displayBankDetails();
        bank.displayUserDetails();
        bank.displayAccountDetails();
        String summary = bank.accountSummary();

        System.out.println("\nEnter Minimum balance: ");
        double minimumBalance = scan.nextDouble();

        boolean result = bank.hasMinimunBalance(minimumBalance);

        System.out.println(summary);

        if (result == true) {
            System.out.println("Minimum balance is maintained.");
        } else {
            System.out.println("Minimum balance not maintained.");
        }
        scan.close();
    }
}
