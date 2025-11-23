import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BankGUI extends JFrame implements ActionListener {

    private JTextField balanceInput;
    private JTextField amountInput;
    private JLabel balanceLabel;
    private double balance = 0.0;

    private JButton setBalanceBtn;
    private JButton depositBtn;
    private JButton withdrawBtn;
    private JButton exitBtn;

    public BankGUI() {
        setTitle("Bank Balance Application");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 2, 5, 5));

        panel.add(new JLabel("Enter Starting Balance:"));
        balanceInput = new JTextField();
        panel.add(balanceInput);

        setBalanceBtn = new JButton("Set Balance");
        setBalanceBtn.addActionListener(this);
        panel.add(setBalanceBtn);
        panel.add(new JLabel(""));

        panel.add(new JLabel("Amount to Deposit/Withdraw:"));
        amountInput = new JTextField();
        panel.add(amountInput);

        depositBtn = new JButton("Deposit");
        withdrawBtn = new JButton("Withdraw");

        depositBtn.addActionListener(this);
        withdrawBtn.addActionListener(this);

        panel.add(depositBtn);
        panel.add(withdrawBtn);

        balanceLabel = new JLabel("Current Balance: $0.00");
        panel.add(balanceLabel);

        exitBtn = new JButton("Exit Program");
        exitBtn.addActionListener(this);
        panel.add(exitBtn);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            if (e.getSource() == setBalanceBtn) {
                balance = Double.parseDouble(balanceInput.getText());
                balanceLabel.setText("Current Balance: $" + balance);
            } 
            else if (e.getSource() == depositBtn) {
                double amount = Double.parseDouble(amountInput.getText());
                balance += amount;
                balanceLabel.setText("Current Balance: $" + balance);
            }
            else if (e.getSource() == withdrawBtn) {
                double amount = Double.parseDouble(amountInput.getText());
                if (amount > balance) {
                    JOptionPane.showMessageDialog(this, "Insufficient Funds!");
                } else {
                    balance -= amount;
                }
                balanceLabel.setText("Current Balance: $" + balance);
            }
            else if (e.getSource() == exitBtn) {
                JOptionPane.showMessageDialog(this,
                        "Final Balance: $" + balance + "\nProgram exiting.");
                System.out.println("Final Balance: $" + balance);
                System.exit(0);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number.");
        }
    }

    public static void main(String[] args) {
        new BankGUI();
    }
}
