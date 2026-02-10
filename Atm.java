import java.time.LocalTime;
import java.util.Random;
import java.util.Scanner;

class Account {
    int accNo, pin, num;
    String name;
    double balance = 0, amount = 0, withdrawAmount = 0;

    void createAccount(Scanner sc, LocalTime l1) {
        Random r = new Random();
        // num = r.nextInt(1000000000 - 100000000);
        num = r.nextInt(900000000) + 100000000;
        // System.out.println("Create Account Number:");
        System.out.println("Your Account Number is Created \nYou'r Account No: " + num);
        System.out.println("Account Created Time = " + l1);
        // sc.nextLine();
        System.out.print("Enter Your Name :");
        name = sc.nextLine();
        sc.nextLine();
        System.out.print("Enter Your Balance:");
        balance = sc.nextDouble();
        if (balance <= 0) {
            System.out.print("Sir Please Input Greater than 0");
            System.exit(0);
        }
        System.out.println("Your Pin Was Created :");
        pin = r.nextInt(9999 - 1111 + 1) + 1000;
        System.out.print("\n\033[1m" + pin + "\033[0m\n");
        // System.out.print("So, Memorises It\n");
    }

    void checkBalance() {
        System.out.println("-------- You'r Balance = " + balance + " ------------");
    }

    void deposit(Scanner sc, LocalTime l1) {
        boolean ask;
        int temp, i = 4;
        String ans;
        System.out.print("You Want to enter Some money Sir:");
        sc.nextLine();
        ans = sc.nextLine().trim().toLowerCase();
        if (ans.equals("no")) {
            ask = false;
            return;
        } else if (ans.equals("yes")) {
            ask = true;
        } else {
            System.out.print("Wrong Input");
            return;

        }
        // sc.nextLine();
        // ask = sc.nextBoolean();

        if (ask) {
            System.out.print("Enter How many Amount You Want to Enter:");
            amount = sc.nextDouble();
            System.out.print("Enter Your Pin sir: ");
            sc.nextLine();
            temp = sc.nextInt();
            if (temp != pin) {
                do {
                    temp = sc.nextInt();
                    System.out.println("You Have only " + i + " Attempts Left Sir");
                    i--;
                    // temp = sc.nextInt();
                    if (i == 0 && temp != pin) {
                        System.out.println("You Card Has Been Blocked \t Too Many Attempts Login Again");
                    }
                } while (temp != pin && i > 0);
            }
            balance += amount;
            System.out.println("Your Amount Will be added Soon");
            System.out.println("Your Updated Balance:" + balance + " \nAt :" + l1);
        }
    }

    void withdraw(Scanner sc) {
        int temp = 0, i = 4;
        System.out.print("You Want to Withdraw Money:");
        sc.nextLine();
        String a = sc.nextLine().toLowerCase().trim();
        if (a.equals("no")) {
            System.out.println("\tThank You");
            return;
        }

        System.out.print("Enter WithDrawn Amount:");
        withdrawAmount = sc.nextDouble();
        if (withdrawAmount > balance) {
            System.out.print("Influence Balance");
            return;
        }
        System.out.print("Enter Account Pin:");
        temp = sc.nextInt();
        if (temp != pin) {
            do {
                System.out.print("Your have Only " + i + " chance left");
                temp = sc.nextInt();
                i--;
                if (i == 0 && temp != pin) {
                    System.out.print("Card Baned Too Many Wrong Attempt");
                    break;
                }

            } while (temp != pin);
        }
        System.out.println("Withdrawn Successfully");

        balance -= withdrawAmount;
        System.out.println("Thankyou.");

    }

    void display() {
        System.out.println("Your Bank Details:");
        System.out.println("Account Number:" + num);
        System.out.println("Account Holder Name:" + name);
        System.out.println("Balance = " + balance);
        System.out.println("Thank You");
        if (balance >= 10) {
            System.out.println("Congrats You Have Such a Big Amount in your Bank Account");
        } else if (balance == 0) {
            System.out.println("Sorry Sir We Cant Store Your Money in our Bank..\n Because You Don't Have Money!");
        } else {
            System.out.println("Thankyou Sir.");
        }
    }

    void rate(Scanner sc) {
        boolean rateUs = false;
        int num1;
        System.out.print("Sir Would You Please Rate Us(True/False):");
        rateUs = sc.nextBoolean();
        if (rateUs) {
            System.out.print("Rate Us Sir:\n(1-4)- Average \t (5-7)- Good \t (8-10)- Excellent : ");
            num1 = sc.nextInt();
            if (num1 >= 1 || num1 <= 4) {
                System.out.print("We try to improve our Experience Sir");
            } else if (num1 >= 5 || num1 <= 7) {
                System.out.println("Thank You Sir");
            } else if (num1 >= 8 || num1 <= 10) {
                System.out.println("Thank you sir we are Happy that you Loved our Experience");
            } else if (num > 0) {
                System.out.println("We Really Sorry Sir You rate us Negative 🥺");
            } else {
                System.out.println("Thank you Sir You Loved Most But Rate (1-10)");
            }
        } else {
            System.out.println("Thankyou For Not rating Us We just Don't Want Your Rating");
        }
    }

    void calling(Scanner sc) {

        LocalTime l1 = LocalTime.now();
        int choice;

        do {

            System.out.println("\n---- MENU ----");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Create Account");
            System.out.println("5. Account Status");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    this.checkBalance();
                    break;

                case 2:
                    this.deposit(sc, l1);
                    break;

                case 3:
                    this.withdraw(sc);
                    break;

                case 4:
                    this.createAccount(sc, l1);
                    break;

                case 5:
                    this.display();
                    break;

                case 6:
                    this.rate(sc);
                    System.out.println("Thank You");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 6);
    }

}

public class Atm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // LocalTime l1 = LocalTime.now();
        Account a1 = new Account();

        a1.calling(sc);


        sc.close();
    }

}
