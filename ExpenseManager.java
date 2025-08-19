import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class ExpenseManager extends JFrame {
    private JTextField nameField, salaryField, savingsField, spendingsBudgetField, spendingAmountField, spendingPlaceField;
    private ArrayList<String> spendingDetails = new ArrayList<>();
    private double totalSalary = 0, savingsBudget = 0, spendingsBudget = 0;
    private String userName = "";

    public ExpenseManager() {
        setTitle("💰 Expense Management System");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel("Expense Tracker", SwingConstants.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 24));
        header.setForeground(new Color(0, 102, 204));
        add(header, BorderLayout.NORTH);

        JPanel inputPanel = new JPanel(new GridLayout(0, 1, 8, 8));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        inputPanel.setBackground(new Color(245, 245, 245));

        nameField = new JTextField();
        salaryField = new JTextField();
        savingsField = new JTextField();
        spendingsBudgetField = new JTextField();
        spendingAmountField = new JTextField();
        spendingPlaceField = new JTextField();

        inputPanel.add(new JLabel("👤 Enter Your Name:"));
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("💵 Enter Total Salary:"));
        inputPanel.add(salaryField);

        inputPanel.add(new JLabel("💰 Set Savings Budget:"));
        inputPanel.add(savingsField);

        inputPanel.add(new JLabel("🧾 Set Spendings Budget:"));
        inputPanel.add(spendingsBudgetField);

        inputPanel.add(new JLabel("💸 Enter Spending Amount:"));
        inputPanel.add(spendingAmountField);

        inputPanel.add(new JLabel("📍Where are you spending this?"));
        inputPanel.add(spendingPlaceField);

        JButton addSpendingButton = new JButton("➕ Add Spending");
        JButton calculateButton = new JButton("📊 Calculate Summary");

        inputPanel.add(addSpendingButton);
        inputPanel.add(calculateButton);

        add(inputPanel, BorderLayout.CENTER);

        addSpendingButton.addActionListener(e -> addSpending());
        calculateButton.addActionListener(e -> showSummaryWindow());
    }

    private void addSpending() {
        try {
            double amount = Double.parseDouble(spendingAmountField.getText());
            String place = spendingPlaceField.getText().trim();

            if (place.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter where you spent the amount.");
                return;
            }

            spendingDetails.add(String.format("Spent Rs. %.2f at %s", amount, place));
            JOptionPane.showMessageDialog(this, "Spending added successfully!");
            spendingAmountField.setText("");
            spendingPlaceField.setText("");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Enter a valid amount.");
        }
    }

    private void showSummaryWindow() {
        try {
            userName = nameField.getText().trim();
            totalSalary = Double.parseDouble(salaryField.getText());
            savingsBudget = Double.parseDouble(savingsField.getText());
            spendingsBudget = Double.parseDouble(spendingsBudgetField.getText());

            if (userName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter your name.");
                return;
            }

            double totalSpendings = 0;
            for (String entry : spendingDetails) {
                String amountPart = entry.split(" ")[2];
                totalSpendings += Double.parseDouble(amountPart);
            }

            double remainingSpendingsBudget = spendingsBudget - totalSpendings;
            double remainingSalary = totalSalary - savingsBudget - totalSpendings;

            JFrame summaryFrame = new JFrame("📄 Expense Summary");
            summaryFrame.setSize(450, 500);
            summaryFrame.setLocationRelativeTo(this);
            summaryFrame.setLayout(new BorderLayout(10, 10));

            JTextArea resultArea = new JTextArea();
            resultArea.setEditable(false);
            resultArea.setFont(new Font("Monospaced", Font.PLAIN, 13));

            StringBuilder bill = new StringBuilder();
            bill.append("======= Expense Summary =======\n");
            bill.append("👤 User: ").append(userName).append("\n");
            bill.append("-------------------------------\n");
            for (String entry : spendingDetails) {
                bill.append("• ").append(entry).append("\n");
            }
            bill.append("\n-------------------------------\n");
            bill.append(String.format("Total Salary: Rs. %.2f\n", totalSalary));
            bill.append(String.format("Savings Budget: Rs. %.2f\n", savingsBudget));
            bill.append(String.format("Spendings Budget: Rs. %.2f\n", spendingsBudget));
            bill.append(String.format("Total Spendings: Rs. %.2f\n", totalSpendings));
            bill.append(String.format("Remaining Spendings Budget: Rs. %.2f\n", remainingSpendingsBudget));
            bill.append(String.format("Remaining Salary: Rs. %.2f\n", remainingSalary));
            bill.append("================================");

            resultArea.setText(bill.toString());

            summaryFrame.add(new JScrollPane(resultArea), BorderLayout.CENTER);
            summaryFrame.setVisible(true);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter all required valid values.");
        }
    }

    public static void showLoginPanel() {
        JFrame loginFrame = new JFrame("Login - Expense Manager");
        loginFrame.setSize(350, 200);
        loginFrame.setLayout(new GridLayout(4, 2, 10, 10));
        loginFrame.setLocationRelativeTo(null);

        JLabel userLabel = new JLabel("Username:");
        JTextField userField = new JTextField();

        JLabel passLabel = new JLabel("Password:");
        JPasswordField passField = new JPasswordField();

        JButton loginButton = new JButton("Login");

        loginFrame.add(userLabel);
        loginFrame.add(userField);
        loginFrame.add(passLabel);
        loginFrame.add(passField);
        loginFrame.add(new JLabel());
        loginFrame.add(loginButton);

        loginFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loginFrame.setVisible(true);

        loginButton.addActionListener(e -> {
            String username = userField.getText();
            String password = new String(passField.getPassword());

            if (username.equals("admin") && password.equals("1234")) {
                loginFrame.dispose();
                ExpenseManager manager = new ExpenseManager();
                manager.setVisible(true);
            } else {
                JOptionPane.showMessageDialog(loginFrame, "Invalid login. Try again.");
            }
        });
    }

    // ✅ MAIN METHOD (required to run)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            showLoginPanel();
        });
    }
}
