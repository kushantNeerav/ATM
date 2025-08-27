
import java.awt.*;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

class Atm {

    private float balance;
    private final int pin = 1507;

    public void checkPin(String inputPin, JFrame frame) {
        if (Integer.parseInt(inputPin) == pin) {
            JOptionPane.showMessageDialog(frame, "Login Successfully");
            showMenu(frame);
        } else {
            JOptionPane.showMessageDialog(frame, "Invalid Pin");
        }
    }

    public void showMenu(JFrame frame) {
        String[] options = {"Check Balance", "Withdraw Money", "Deposit Money", "Exit"};
        int choice = JOptionPane.showOptionDialog(frame, "Select an option", "ATM Menu",
                JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, options, options[0]);

        switch (choice) {
            case 0:
                checkBalance(frame);
                break;
            case 1:
                withdrawMoney(frame);
                break;
            case 2:
                depositMoney(frame);
                break;
            case 3:
                System.exit(0);
                break;
            default:
                JOptionPane.showMessageDialog(frame, "Enter a valid choice");
        }
    }

    public void checkBalance(JFrame frame) {
        JOptionPane.showMessageDialog(frame, "Balance = " + balance);
        showMenu(frame);
    }

    public void withdrawMoney(JFrame frame) {
        String amountStr = JOptionPane.showInputDialog(frame, "Enter amount you want to withdraw");
        if (amountStr != null) {
            int amount = Integer.parseInt(amountStr);
            if (amount > balance) {
                JOptionPane.showMessageDialog(frame, "Insufficient Balance");
            } else {
                balance -= amount;
                JOptionPane.showMessageDialog(frame, "Amount Withdrawn Successfully");
            }
        }
        showMenu(frame);
    }

    public void depositMoney(JFrame frame) {
        String amountStr = JOptionPane.showInputDialog(frame, "Enter amount to deposit");
        if (amountStr != null) {
            int amt = Integer.parseInt(amountStr);
            balance += amt;
            JOptionPane.showMessageDialog(frame, "Amount Deposited Successfully");
        }
        showMenu(frame);
    }
}

public class Blackboxai {

    public static void main(String[] args) {
        JFrame frame = new JFrame("ATM Machine");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        frame.setLayout(new FlowLayout());

        Atm atm = new Atm();

        String pin = JOptionPane.showInputDialog(frame, "Enter Your Pin");
        if (pin != null) {
            atm.checkPin(pin, frame);
        }

        frame.setVisible(true);
    }
}
