
import java.util.Scanner;

public class BankApplication {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Enter No of Account to Create: ");
        int noOfAccount = scan.nextInt();
        scan.nextLine();

        Bank bankAccounts[] = new Bank[noOfAccount];

        for (int i = 0; i < bankAccounts.length; i++) {

            System.out.println("Enter Details of Account-" + (i + 1));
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
            scan.nextLine();

            Bank bank = new Bank(bankName, userId, userName, accountNumber, accountType, balance);

            bankAccounts[i] = bank;

        }

        while (true) {
            System.out.println("===========================");
            System.out.println("   BANK APPLICATION MENU");
            System.out.println("===========================");
            System.out.println("1.Display All Accounts Details");
            System.out.println("2.Deposit Amount");
            System.out.println("3.Withdraw Amount");
            System.out.println("4.Check Balance");
            System.out.println("5.Display Account Summary");
            System.out.println("6.Check Minimum Balance");
            System.out.println("0.Exit");

            System.out.println("\nEnter Your Choice: ");
            int choice = scan.nextInt();

            Bank selectedAccount = null;
            if (choice >= 2 && choice <= 6) {
                System.out.println("Enter Account Number: ");
                long selectedAccountNumber = scan.nextLong();

                for (int i = 0; i < bankAccounts.length; i++) {
                    boolean result = bankAccounts[i].matchesAccountNumber(selectedAccountNumber);
                    if (result) {
                        selectedAccount = bankAccounts[i];
                        break;
                    }
                }

                if (selectedAccount == null) {
                    System.out.println("Account not found.\n");
                    continue;
                }
            }

            switch (choice) {
                case 1:

                    System.out.println("    ALL ACCOUNTS DETAILS\n");
                    for (int i = 0; i < bankAccounts.length; i++) {

                        System.out.println("===========================");
                        System.out.println("  ACCOUNT-" + (i + 1) + " DETAILS");
                        System.out.println("===========================");
                        bankAccounts[i].displayCompleteDetails();
                        System.out.println("");

                    }
                    break;

                case 2:
                    System.out.println("Enter Deposit Amount: ");
                    double depositAmount = scan.nextDouble();

                    while (depositAmount <= 0) {

                        System.out.println("Invalid Amount, Amount should be greater than Zero, Not " + depositAmount);
                        System.out.println("Re-Enter Deposit Amount: ");
                        depositAmount = scan.nextDouble();
                    }
                    boolean result = selectedAccount.deposit(depositAmount);
                    if (result) {
                        System.out.println("Deposit Successfully.");
                        System.out.println("Your Account Balance: " + selectedAccount.checkBalance() + "\n");
                    } else {
                        System.out.println("Deposit Failed. Retry!\n");
                    }
                    break;

                case 3:
                    System.out.println("Enter Withdraw Amount: ");
                    double withdrawAmount = scan.nextDouble();
                    while (withdrawAmount <= 0) {

                        System.out.println("Invalid Amount, Amount should be greater than Zero, Not " + withdrawAmount);
                        System.out.println("Re-Enter Withdraw Amount: ");
                        withdrawAmount = scan.nextDouble();
                    }
                    while (withdrawAmount > selectedAccount.checkBalance()) {

                        System.out.println("Invalid Amount, Amount is greater than your balance: " + selectedAccount.checkBalance());
                        System.out.println("Re-Enter Withdraw Amount: ");
                        withdrawAmount = scan.nextDouble();
                    }

                    result = selectedAccount.withdraw(withdrawAmount);
                    if (result) {
                        System.out.println("Withdraw Successfully.");
                        System.out.println("Your Account Balance: " + selectedAccount.checkBalance() + "\n");
                    } else {
                        System.out.println("Withdraw Failed. Retry!\n");
                    }
                    break;

                case 4:
                    double balance = selectedAccount.checkBalance();
                    System.out.println("Your Account Balance: " + balance + "\n");
                    break;

                case 5:
                    System.out.println("===========================");
                    System.out.println("   YOUR ACCOUNT SUMMARY");
                    System.out.println("===========================");
                    String summary = selectedAccount.accountSummary();
                    System.out.println(summary + "\n");
                    break;

                case 6:
                    System.out.println("Enter Minimum balance: ");
                    double minimumBalance = scan.nextDouble();

                    while (minimumBalance <= 0) {

                        System.out.println("Invalid Amount, Amount should be greater than Zero, Not " + minimumBalance);
                        System.out.println("Re-Enter Minimum balance: ");
                        minimumBalance = scan.nextDouble();
                    }

                    result = selectedAccount.hasMinimumBalance(minimumBalance);

                    if (result == true) {
                        System.out.println("Minimum balance is maintained.\n");
                    } else {
                        System.out.println("Minimum balance not maintained.\n");
                    }
                    break;

                case 0:
                    System.out.println("Thank you for using Bank Application!");
                    scan.close();
                    return;

                default:

                    System.out.println("Invalid Choice. Please enter a value between 0 to 6\n");
                    break;

            }

        }

    }
}
