
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class BankGUI extends JFrame implements ActionListener {

    private BankAccount account;
    private JTextField amountField;
    private JLabel balanceLabel;

    private JButton depositButton;
    private JButton withdrawButton;
    private JButton showBalanceButton;
    private JButton exitButton;

    public BankGUI() {

        // Ask the end user for their initial balance
        String input = JOptionPane.showInputDialog("Enter initial balance: ");
        double initialBalance = Double.parseDouble(input);
        account = new BankAccount(initialBalance);

        // Set up frame
        setTitle("Bank Balance Tool");
        setSize(600,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // JPanel
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5, 1));

        // Components
        amountField = new JTextField();
        balanceLabel = new JLabel("Balance: $" + account.getBalance());

        depositButton = new JButton("Deposit");
        withdrawButton = new JButton("Withdraw");
        showBalanceButton = new JButton("Show Balance");
        exitButton = new JButton("Exit");

        depositButton.addActionListener(this);
        withdrawButton.addActionListener(this);
        showBalanceButton.addActionListener(this);
        exitButton.addActionListener(this);

        // Add components to panel
        panel.add(new JLabel("Enter Amount:"));
        panel.add(amountField);
        panel.add(depositButton);
        panel.add(withdrawButton);
        panel.add(showBalanceButton);
        panel.add(exitButton);
        panel.add(balanceLabel);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed (ActionEvent e) {
        String text = amountField.getText();
        double amount = 0;

        try {
            if (!text.isEmpty()) {
                amount = Double.parseDouble(text);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid number!");
            return;
        }

        if (e.getSource() == depositButton) {
            account.deposit(amount);
        } else if (e.getSource() == withdrawButton) {
            account.withdraw(amount);
        } else if (e.getSource() == showBalanceButton) {
            balanceLabel.setText("Balance: $" + account.getBalance());
        } else if (e.getSource() == exitButton) {
            JOptionPane.showMessageDialog(this,
                    "Final Balance: $" + account.getBalance());
            System.exit(0);
        }

            // Update balance display automatically
            balanceLabel.setText("Balance: $" + account.getBalance());
        }


}







void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    new BankGUI();
}
