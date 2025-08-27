
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Twoblackboxai {

    private JFrame frame;
    private JPanel cardPanel;
    private CardLayout cardLayout;
    private float balance = 1000.0f; // Initial balance
    private final int pin = 1507;

    private JTextField pinField;
    private JLabel balanceLabel;

    public Twoblackboxai() {
        initialize();
    }

    private void initialize() {
        // Create main frame
        frame = new JFrame("ATM Machine");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLocationRelativeTo(null);

        // Create card layout for panel switching
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        // Create different panels
        createPinPanel();
        createMenuPanel();
        createBalancePanel();
        createWithdrawPanel();
        createDepositPanel();

        frame.add(cardPanel);
        frame.setVisible(true);
    }

    private void createPinPanel() {
        JPanel pinPanel = new JPanel(new GridBagLayout());
        pinPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Title
        JLabel titleLabel = new JLabel("ATM MACHINE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        pinPanel.add(titleLabel, gbc);

        // Image placeholder (ATM machine)
        JLabel imageLabel = new JLabel("🏧", SwingConstants.CENTER);
        imageLabel.setFont(new Font("Arial", Font.PLAIN, 40));
        pinPanel.add(imageLabel, gbc);

        // PIN label
        JLabel pinLabel = new JLabel("Enter Your PIN:");
        pinLabel.setFont(new Font("Arial", Font.BOLD, 14));
        pinPanel.add(pinLabel, gbc);

        // PIN field
        pinField = new JPasswordField(15);
        pinField.setFont(new Font("Arial", Font.PLAIN, 14));
        pinPanel.add(pinField, gbc);

        // Login button
        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setBackground(new Color(50, 150, 50));
        loginButton.setForeground(Color.WHITE);
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    int enteredPin = Integer.parseInt(pinField.getText());
                    if (enteredPin == pin) {
                        cardLayout.show(cardPanel, "MENU");
                    } else {
                        JOptionPane.showMessageDialog(frame, "Invalid PIN!");
                        pinField.setText("");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid PIN!");
                    pinField.setText("");
                }
            }
        });
        pinPanel.add(loginButton, gbc);

        cardPanel.add(pinPanel, "PIN");
    }

    private void createMenuPanel() {
        JPanel menuPanel = new JPanel(new GridBagLayout());
        menuPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 5, 10, 5);

        // Welcome message
        JLabel welcomeLabel = new JLabel("Welcome to ATM");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        welcomeLabel.setHorizontalAlignment(SwingConstants.CENTER);
        menuPanel.add(welcomeLabel, gbc);

        // Create buttons
        JButton balanceButton = createMenuButton("Check Balance");
        JButton withdrawButton = createMenuButton("Withdraw Money");
        JButton depositButton = createMenuButton("Deposit Money");
        JButton exitButton = createMenuButton("Exit");

        // Add action listeners
        balanceButton.addActionListener(e -> cardLayout.show(cardPanel, "BALANCE"));
        withdrawButton.addActionListener(e -> cardLayout.show(cardPanel, "WITHDRAW"));
        depositButton.addActionListener(e -> cardLayout.show(cardPanel, "DEPOSIT"));
        exitButton.addActionListener(e -> System.exit(0));

        // Add buttons to panel
        menuPanel.add(balanceButton, gbc);
        menuPanel.add(withdrawButton, gbc);
        menuPanel.add(depositButton, gbc);
        menuPanel.add(exitButton, gbc);

        cardPanel.add(menuPanel, "MENU");
    }

    private JButton createMenuButton(String text) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setBackground(new Color(70, 130, 180));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(200, 40));
        return button;
    }

    private void createBalancePanel() {
        JPanel balancePanel = new JPanel(new GridBagLayout());
        balancePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 5, 10, 5);

        // Balance title
        JLabel titleLabel = new JLabel("ACCOUNT BALANCE");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        balancePanel.add(titleLabel, gbc);

        // Balance display
        balanceLabel = new JLabel(String.format("₹%.2f", balance));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 24));
        balanceLabel.setHorizontalAlignment(SwingConstants.CENTER);
        balanceLabel.setForeground(new Color(0, 100, 0));
        balancePanel.add(balanceLabel, gbc);

        // Back button
        JButton backButton = createBackButton();
        balancePanel.add(backButton, gbc);

        cardPanel.add(balancePanel, "BALANCE");
    }

    private void createWithdrawPanel() {
        JPanel withdrawPanel = new JPanel(new GridBagLayout());
        withdrawPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 5, 10, 5);

        // Title
        JLabel titleLabel = new JLabel("WITHDRAW MONEY");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        withdrawPanel.add(titleLabel, gbc);

        // Amount label
        JLabel amountLabel = new JLabel("Enter Amount:");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        withdrawPanel.add(amountLabel, gbc);

        // Amount field
        JTextField amountField = new JTextField(15);
        amountField.setFont(new Font("Arial", Font.PLAIN, 14));
        withdrawPanel.add(amountField, gbc);

        // Withdraw button
        JButton withdrawButton = new JButton("Withdraw");
        withdrawButton.setFont(new Font("Arial", Font.BOLD, 14));
        withdrawButton.setBackground(new Color(220, 20, 60));
        withdrawButton.setForeground(Color.WHITE);
        withdrawButton.addActionListener(e -> {
            try {
                float amount = Float.parseFloat(amountField.getText());
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid amount!");
                } else if (amount > balance) {
                    JOptionPane.showMessageDialog(frame, "Insufficient balance!");
                } else {
                    balance -= amount;
                    JOptionPane.showMessageDialog(frame, String.format("₹%.2f withdrawn successfully!", amount));
                    amountField.setText("");
                    cardLayout.show(cardPanel, "MENU");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid amount!");
            }
        });
        withdrawPanel.add(withdrawButton, gbc);

        // Back button
        JButton backButton = createBackButton();
        withdrawPanel.add(backButton, gbc);

        cardPanel.add(withdrawPanel, "WITHDRAW");
    }

    private void createDepositPanel() {
        JPanel depositPanel = new JPanel(new GridBagLayout());
        depositPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridwidth = GridBagConstraints.REMAINDER;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 5, 10, 5);

        // Title
        JLabel titleLabel = new JLabel("DEPOSIT MONEY");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        depositPanel.add(titleLabel, gbc);

        // Amount label
        JLabel amountLabel = new JLabel("Enter Amount:");
        amountLabel.setFont(new Font("Arial", Font.BOLD, 14));
        depositPanel.add(amountLabel, gbc);

        // Amount field
        JTextField amountField = new JTextField(15);
        amountField.setFont(new Font("Arial", Font.PLAIN, 14));
        depositPanel.add(amountField, gbc);

        // Deposit button
        JButton depositButton = new JButton("Deposit");
        depositButton.setFont(new Font("Arial", Font.BOLD, 14));
        depositButton.setBackground(new Color(50, 150, 50));
        depositButton.setForeground(Color.WHITE);
        depositButton.addActionListener(e -> {
            try {
                float amount = Float.parseFloat(amountField.getText());
                if (amount <= 0) {
                    JOptionPane.showMessageDialog(frame, "Please enter a valid amount!");
                } else {
                    balance += amount;
                    JOptionPane.showMessageDialog(frame, String.format("₹%.2f deposited successfully!", amount));
                    amountField.setText("");
                    cardLayout.show(cardPanel, "MENU");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Please enter a valid amount!");
            }
        });
        depositPanel.add(depositButton, gbc);

        // Back button
        JButton backButton = createBackButton();
        depositPanel.add(backButton, gbc);

        cardPanel.add(depositPanel, "DEPOSIT");
    }

    private JButton createBackButton() {
        JButton backButton = new JButton("Back to Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setBackground(new Color(100, 100, 100));
        backButton.setForeground(Color.WHITE);
        backButton.addActionListener(e -> cardLayout.show(cardPanel, "MENU"));
        return backButton;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                e.printStackTrace();
            }
            new Twoblackboxai();
        });
    }
}
