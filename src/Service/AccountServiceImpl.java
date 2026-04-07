package Service;

import java.util.Scanner;
import Entity.View;

public class AccountServiceImpl implements AccountService {

    View a = new View();
    Scanner sc = new Scanner(System.in);

    @Override
    public void createAccount() {
        System.out.println("------Welcome-----");
        System.out.println("Let's Create Account");

        System.out.println("Enter Account Holder Name: ");
        a.setAccountholdername(sc.next());
        System.out.println("Enter the Account No: ");
        a.setAccNo(sc.nextLong());
        System.out.println("Enter the Adhar Number: ");
        a.setAdharNo(sc.nextLong());
        System.out.println("Enter the Mobile No: ");
        a.setMoblileNo(sc.nextLong());
        System.out.println("Enter the Pan No: ");
        a.setPanNo(sc.next());
        System.out.println("Enter the Address: ");
        a.setAddress(sc.next());
        System.out.println("Enter the Account Balance: ");
        a.setAccBalance(sc.nextDouble());
        System.out.println("Enter the Branch: ");
        a.setBranch(sc.next());
        System.out.println("Enter the City :");
        a.setCity(sc.next());
        
        System.out.println(a.getAccountholdername() + "'s Data Successfully Added");
        System.out.println("Data Added Successfully");
    }

    @Override
    public void showAccountDetails() {
        System.out.println("Enter the account number that you want to see the details: ");
        long InAccno = sc.nextLong();
        if (a.getAccNo() == InAccno) {
            System.out.println("Account Details: " + a.toString());
        } else {
            System.out.println("Invalid Number!!! Please try Again.");
        }
    }

    @Override
    public void depositeMoney() {
        System.out.println("Enter the Account Number: ");
        long InaccNo = sc.nextLong();
        if (a.getAccNo() == InaccNo) {
            System.out.println("Enter the Amount that you want to deposite:");
            double Inam = sc.nextDouble();

            double newbalance = a.getAccBalance() + Inam;
            a.setAccBalance(newbalance);
            System.out.println("Deposite Amount: " + Inam);
            System.out.println("The Amount After Deposit: " + a.getAccBalance());
        } else {
            System.out.println("Invalid Account Number");
        }
    }

    @Override
    public void withedrewMony() {
        System.out.println("Enter the Account Number: ");
        long InaccNo = sc.nextLong();
        if (a.getAccNo() == InaccNo) {
            System.out.println("Enter the Amount that you want to Withdraw: ");
            double Inam = sc.nextDouble();

            if (Inam <= a.getAccBalance()) {
                double newBal = a.getAccBalance() - Inam;
                // Added: Update the actual balance in the object
                a.setAccBalance(newBal); 
                System.out.println("The Amount you Withdrew: " + Inam);
                System.out.println("Current Account Balance: " + a.getAccBalance());
            } else {
                System.out.println("Insufficient Balance!!");
            }
        } else {
            System.out.println("Invalid Account Number!! Please try Again");
        }
    }

    @Override
    public void showBalance() {
        System.out.println("Enter the Account Number: ");
        long InaccNo = sc.nextLong();
        if (a.getAccNo() == InaccNo) {
            System.out.println("The Account Balance: " + a.getAccBalance());
        } else {
            System.out.println("Invalid Account Number!");
        }
    }

    @Override
    public void updateAccountDetils() {
        System.out.println("Enter your Account Number to Update Details: ");
        long InaccNo = sc.nextLong();
        
        if (a.getAccNo() == InaccNo) {
            System.out.println("--- Update Menu ---");
            System.out.println("1. Update Mobile Number");
            System.out.println("2. Update Address");
            System.out.println("3. Update City");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            
            switch(choice) {
                case 1:
                    System.out.println("Enter New Mobile Number:");
                    a.setMoblileNo(sc.nextLong());
                    break;
                case 2:
                    System.out.println("Enter New Address:");
                    a.setAddress(sc.next());
                    break;
                case 3:
                    System.out.println("Enter New City:");
                    a.setCity(sc.next());
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
            System.out.println("Details Updated Successfully.");
        } else {
            System.out.println("Account Not Found!");
        }
    }

    @Override
    public void showUpdatedAccountDetails() {
        // Reusing your showAccountDetails logic
        System.out.println("Displaying Updated Records...");
        showAccountDetails();
    }

    @Override
    public void exitApplication() {
        System.out.println("Thank you for using our Banking Application. Goodbye!");
        System.exit(0);
    }
}