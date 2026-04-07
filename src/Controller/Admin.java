package Controller;

import java.util.Scanner;
import Service.AccountService;
import Service.AccountServiceImpl;

public class Admin {
    public static void main(String[] args) {
        System.out.println("*****WELCOME TO BANK APPLICATION*****");
        Scanner sc = new Scanner(System.in);
        boolean flag = true;
        AccountService sr = new AccountServiceImpl();

        while (flag) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create Account");
            System.out.println("2. Show Account Details ");
            System.out.println("3. Deposite Money");
            System.out.println("4. Withedrew Money");
            System.out.println("5. Show Balance");
            System.out.println("6. Update Account Details");
            System.out.println("7. Show Updated Account details ");
            System.out.println("8. Exit Application");

            System.out.println("Enter the Operation No. that you want to execute:");
            int Choice = sc.nextInt();

            switch (Choice) {
                case 1:
                    sr.createAccount();
                    break;
                case 2:
                    sr.showAccountDetails();
                    break;
                case 3:
                    sr.depositeMoney();
                    break;
                case 4:
                    sr.withedrewMony();
                    break;
                case 5:
                    sr.showBalance();
                    break;
                case 6:
                    sr.updateAccountDetils();
                    break;
                case 7:
                    sr.showUpdatedAccountDetails();
                    break;
                case 8:
                    // Setting flag to false stops the while loop
                    flag = false;
                    sr.exitApplication();
                    break;
                default:
                    System.out.println("Invalid Choice! Please enter a number between 1 and 8.");
                    break;
            }
        }
        sc.close(); // Good practice to close the scanner
    }
}