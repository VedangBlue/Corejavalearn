package for_loop1;

import java.util.Scanner;

public class ATM {

    static Scanner sc = new Scanner(System.in);

    static double Bal = 0.0;

      public static void Deposit() {

        System.out.println("Enter the amount to deposit");
        double dep = sc.nextDouble();

        if (dep >= 100) {
            Bal = Bal + dep;
            System.out.println(dep + " amount has been deposited successfully");
        } 
        else {
            System.err.println("Please enter the amount greater than Rs.100");
            Deposit();
        }
    }

    public static void withdraw() {

        System.out.println("Enter the amount to withdraw");
        double wet = sc.nextDouble();

        if (Bal < 100) {
            System.out.println("Balance insufficient...please deposit");
            choice();
        } 
        else if (wet < 100) {
            System.err.println("Please enter the amount greater than Rs.100");
            withdraw();
        } 
        else if (wet > Bal) {
            System.err.println("Insufficient balance");
            withdraw();
        } 
        else {
            Bal = Bal - wet;
            System.out.println(wet + " amount has been withdrawn successfully");
        }
    }

    public static void choice() {

        System.out.println("\nEnter your choice..");
        System.out.println("1. DEPOSIT");
        System.out.println("2. WITHDRAW");
        System.out.println("3. CHECK BALANCE");

        int a = sc.nextInt();

        switch (a) {

        case 1:
            Deposit();
            break;

        case 2:
            withdraw();
            break;

        case 3:
            System.out.println("Your current Balance is " + Bal);
            break;

        default:
            System.out.println("Invalid choice..");
        }
    }

    public static void Transaction() {

        choice();

        System.out.println("Do you want to continue...yes/no");
        String option = sc.next();

        if (option.equalsIgnoreCase("yes")) {
            Transaction();
        } 
        else if (option.equalsIgnoreCase("no")) {
            System.out.println("Thank you for using our service");
        } 
        else {
            System.out.println("Invalid option");
        }
    }

    public static void pinverify() {

        String CP = "1234";
        String pin;

        for (int i = 1; i <= 3; i++) {

            System.out.println("Enter your pin number");
            pin = sc.next();

            if (pin.equals(CP)) {

                System.out.println("PIN is valid");
                Transaction();
                break;
            } 
            else {

                if (i < 3) {
                    System.out.println("PIN is invalid");
                    System.out.println("You have " + (3 - i) + " attempt(s) remaining");
                } 
                else {
                    System.out.println("Your account is blocked");
                }
            }
        }
    }

    public static void main(String[] args) {

        pinverify();

    }
}