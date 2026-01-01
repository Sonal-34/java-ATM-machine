package ATM_Machine;

import java.util.Scanner;

class ATM
{
    float Balance;
    int PIN = 1235;
    Scanner s = new Scanner(System.in);

    public void checkPin(){
        System.out.println("Enter your Pin: ");
        int enterPin = s.nextInt();
        if(enterPin == PIN){
            menu();
        }
        else
        {
            System.out.println("enter a valid pin ");
        }
    }
    public void menu()
    {
        System.out.println("Enter your Choice: ");
        System.out.println("1. Check Account Balance ");
        System.out.println("2. Withdraw Money ");
        System.out.println("3. Deposit Money");
        System.out.println("4. Exit");

        int choice = s.nextInt();
        switch (choice) {
            case 1:
                checkBalance();
                break;

            case 2:
                withdrawMoney();
                break;

            case 3:
                depositMoney();
                break;

            case 4:
                System.out.println("Thank you for using ATM!");
                System.exit(0);
                break;

            default:
                System.out.println("Invalid choice!");
                menu();
            }
    }

    public void checkBalance()
    {
        System.out.println("Balance: " + Balance);
        menu();
    }
    public void withdrawMoney()
    {
        System.out.println("Enter amount to withdraw: ");
        float amount = s.nextFloat();
        if(amount > Balance)
        {
            System.out.println("Insufficient Balance");
        }
        else
        {
            Balance = Balance - amount;
            System.out.println("Money Withdrawn Successful");
        }
        menu();
    }
    public void depositMoney(){
        System.out.println("Enter the amount: ");
        float amount = s.nextFloat();
        Balance = Balance + amount;
        System.out.println("Money Deposited Successful");
        menu();
    }
}

public class ATMMachine {
    public static void main(String[] args) {
       ATM obj = new ATM();
       obj.checkPin();
    }
}
