package Program2;

import java.util.Scanner;

class ATMBankingSystem {

    public static void main(String[] args) {

        double balance = 1000;

        double amount;
        int choise = 0;
        double lastTrnsAmount=0;
        double dailyWithdrawLimit=0;

        int pin=1234;
        int password; //user
        int attempts=0;
        int inValidCount=0;
        int transactionCount=0;

        boolean authenticated=false;
        String transactionType ="No Transaction yet ";

        Scanner sc = new Scanner(System.in);


        System.out.println("WELCOME TO ATM BANKING SYSTEM");

        while(attempts<3 && !authenticated)
        {
            System.out.println("Enter Your 4 digit password :");

            password=sc.nextInt();

            if(password==pin) {
                authenticated=true;
                System.out.println("Pin Varified successfully");

            }else {
                System.out.println("Incorrect PIN.");
                attempts++;
                if(attempts<3) {

                    System.out.println("Attempts remaining: "+ (3-attempts));
                }
            }

        }
        if(!authenticated) {  //!true

            System.out.println( "Too many incorrect Pin Enter. Session terminated");
        }else {

            //ATM
            while (choise != 7) {

                System.out.println("ATM BANKING SYSTEM");

                System.out.println("1 Check Balance");

                System.out.println("2 Deposit Money");

                System.out.println("3 Withdraw Money");

                System.out.println("4 Mini Statement");

                System.out.println("5 Traansaction count");

                System.out.println("6 Change  Pin");

                System.out.println("7 Exit");

                System.out.println("Enter your choise : ");

                choise = sc.nextInt();

                switch (choise) {
                    // Check Balance
                    case 1:
                        System.out.println("current Balance :" + balance);
                        break;

                    // Deposit
                    case 2:
                        System.out.println("Enter Deposit Amount : ");

                        amount = sc.nextDouble(); // 3000

                        if (amount <= 0) {

                            System.out.println("Invalid Deposit amount");

                        } else {

                            balance = balance + amount; // 13000

                            transactionCount++;

                            lastTrnsAmount=amount;

                            transactionType = "Deposit";

                            System.out.println("Amount deposited sucessfully ");

                            System.out.println("Updated Balance :" + balance);
                        }
                        break;
                    // withdraw Money
                    case 3:
                        System.out.println("Enter Your Withdraw Amount :");

                        amount = sc.nextDouble(); // 500

                        if (amount <= 0) {
                            System.out.println("Invalid Withdraw Amount");
                        } else if(amount>5000) {
                            System.out.println("Maximum Withdrawal per transaction is 5000");
                        }else if(amount>balance)
                        {
                            System.out.println("Insufficient balance.");
                        }else if(dailyWithdrawLimit+amount>10000) {
                            System.out.println("Daily Withdrawal limit of 10000 is exceeded");
                        }else {
                            balance=balance-amount;
                            dailyWithdrawLimit=dailyWithdrawLimit+amount; //4000
                            lastTrnsAmount=amount;
                            transactionType="Withdrawal";
                            transactionCount++;
                            System.out.println("Withdraw Successful");

                            System.out.println("Updated Balance :" + balance);

                        }
                        break;

                    //mini statement
                    case 4:
                        System.out.println("====MINI STATEMENT==== ");

                        System.out.println("Current balance"+balance);
                        System.out.println("Last Transaction "+transactionType);
                        if(transactionCount>0) {
                            System.out.println("Last Transaction amount"+lastTrnsAmount);
                        }
                        System.out.println("Todays witdrawal :"+dailyWithdrawLimit);

                        break;

                    case 5:
                        System.out.println("Successful transactions :" + transactionCount);

                        break;
                    //change Pin
                    case 6:
                        System.out.println("Enter current PIN :" );

                        password=sc.nextInt();
                        if(password==pin) {

                            System.out.println("Enter new 4-digit PIN");

                            int newpin=sc.nextInt();

                            if(newpin>=1000 && newpin<=9999) {
                                pin=newpin;
                                System.out.println("PIN changed succssfully");
                            }else {
                                System.out.println("Invalid PIn enter exactly 4 digit");
                            }
                        }else {
                            System.out.println("Incorrect current pin .Pin not changed");
                        }

                        break;
                    // Exit
                    case 7:
                        System.out.println("Thank You for Using our ATM");
                        break;
                    default:
                        System.out.println("Invalid choise Please Try again !!");
                }

            }
        }
    }

}