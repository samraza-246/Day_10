import javax.swing.*;
import java.awt.event.*;

public class CalculatorGUI extends JFrame implements ActionListener {
    // Components
    JLabel lblFirst, lblSecond, lblResult;
    JTextField txtFirst, txtSecond, txtResult;
    JButton btnAdd, btnSub, btnMul, btnReset;

    public CalculatorGUI() {
        // Frame setup
        setTitle("Simple Calculator");
        setSize(400, 300);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        lblFirst = new JLabel("Enter First Number:");
        lblFirst.setBounds(50, 50, 150, 30);
        add(lblFirst);

        lblSecond = new JLabel("Enter Second Number:");
        lblSecond.setBounds(50, 90, 150, 30);
        add(lblSecond);

        lblResult = new JLabel("Result:");
        lblResult.setBounds(50, 130, 150, 30);
        add(lblResult);

        // TextFields
        txtFirst = new JTextField();
        txtFirst.setBounds(200, 50, 120, 30);
        add(txtFirst);

        txtSecond = new JTextField();
        txtSecond.setBounds(200, 90, 120, 30);
        add(txtSecond);

        txtResult = new JTextField();
        txtResult.setBounds(200, 130, 120, 30);
        txtResult.setEditable(false); // Result field should not be editable
        add(txtResult);

        // Buttons
        btnAdd = new JButton("Add");
        btnAdd.setBounds(50, 180, 80, 30);
        btnAdd.addActionListener(this);
        add(btnAdd);

        btnSub = new JButton("Sub");
        btnSub.setBounds(140, 180, 80, 30);
        btnSub.addActionListener(this);
        add(btnSub);

        btnMul = new JButton("Multiply");
        btnMul.setBounds(230, 180, 100, 30);
        btnMul.addActionListener(this);
        add(btnMul);

        btnReset = new JButton("Reset");
        btnReset.setBounds(150, 220, 100, 30);
        btnReset.addActionListener(this);
        add(btnReset);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            double num1 = Double.parseDouble(txtFirst.getText());
            double num2 = Double.parseDouble(txtSecond.getText());
            double result = 0;

            if (e.getSource() == btnAdd) {
                result = num1 + num2;
            } else if (e.getSource() == btnSub) {
                result = num1 - num2;
            } else if (e.getSource() == btnMul) {
                result = num1 * num2;
            } else if (e.getSource() == btnReset) {
                txtFirst.setText("");
                txtSecond.setText("");
                txtResult.setText("");
                return;
            }

            txtResult.setText(String.valueOf(result));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numbers!");
        }
    }

    public static void main(String[] args) {
        new CalculatorGUI();
    }
}
