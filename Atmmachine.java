
import java.util.*;

class Atm {

    float Balance;
    int Pin = 1507;

    public void checkpin() {
        System.out.println("Enter Your Pin");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        if (num == Pin) {
            System.out.println("Login Successfully");
            menu();

        } else {
            System.out.println("Enter In-Valid Pin");
        }
    }

    public void menu() {
        System.out.println("Enter Your Choice:-");
        System.out.println("1-Check-Balance");
        System.out.println("2-Withdrawl Money");
        System.out.println("3-Deposit Money");
        System.out.println("4-Exit");
        Scanner sc = new Scanner(System.in);
        int opt = sc.nextInt();
        switch (opt) {
            case 1:
                if (opt == 1) {
                    checkbalance();
                    break;
                }

            case 2:
                if (opt == 2) {
                    withdrawlmoney();
                    break;
                }
            case 3:
                if (opt == 3) {
                    depositmoney();
                    break;
                }
            case 4:
                if (opt == 4) {
                    break;
                }
                deafult:
                {
                    System.out.println("Enter a valid choice");
                }

        }

    }

    public void checkbalance() {
        System.out.println("Balance = " + Balance);
        System.out.println();
        menu();
    }

    public void withdrawlmoney() {
        System.out.println("Enter amount you want to withdrawl");
        Scanner sc = new Scanner(System.in);
        int amount = sc.nextInt();

        if (amount > Balance) {
            System.out.println("In-Sufficient Balance");
        } else {
            Balance = amount - Balance;
            System.out.println("Amount Withdrawl Successfully");
        }
        System.out.println();
        menu();
    }

    public void depositmoney() {
        System.out.println("Enter amount ");
        Scanner sc = new Scanner(System.in);
        int amt = sc.nextInt();
        Balance = amt + Balance;
        System.out.println("Amount deposit successfully");
        System.out.println();
        menu();
    }

}

public class Atmmachine {

    public static void main(String... s) {
        Atm obj = new Atm();
        obj.checkpin();

    }
}
