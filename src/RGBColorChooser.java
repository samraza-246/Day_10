import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RGBColorChooser extends JFrame implements ActionListener {
    private JComboBox<Integer> redBox, greenBox, blueBox;
    private JButton btnShow;
    private JPanel panel;

    public RGBColorChooser() {
        // Frame setup
        setTitle("RGB Color Chooser");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Panel to show background color
        panel = new JPanel();
        panel.setBounds(50, 50, 380, 150);
        panel.setBackground(Color.WHITE);
        add(panel);

        // Labels
        JLabel lblRed = new JLabel("Red:");
        lblRed.setBounds(50, 220, 50, 30);
        add(lblRed);

        JLabel lblGreen = new JLabel("Green:");
        lblGreen.setBounds(150, 220, 50, 30);
        add(lblGreen);

        JLabel lblBlue = new JLabel("Blue:");
        lblBlue.setBounds(250, 220, 50, 30);
        add(lblBlue);

        // ComboBoxes with values 0–255
        Integer[] values = new Integer[256];
        for (int i = 0; i <= 255; i++) {
            values[i] = i;
        }

        redBox = new JComboBox<>(values);
        redBox.setBounds(50, 250, 70, 30);
        add(redBox);

        greenBox = new JComboBox<>(values);
        greenBox.setBounds(150, 250, 70, 30);
        add(greenBox);

        blueBox = new JComboBox<>(values);
        blueBox.setBounds(250, 250, 70, 30);
        add(blueBox);

        // Button
        btnShow = new JButton("Show Output");
        btnShow.setBounds(350, 250, 120, 30);
        btnShow.addActionListener(this);
        add(btnShow);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int r = (int) redBox.getSelectedItem();
        int g = (int) greenBox.getSelectedItem();
        int b = (int) blueBox.getSelectedItem();

        Color chosenColor = new Color(r, g, b);
        panel.setBackground(chosenColor);
    }

    public static void main(String[] args) {
        new RGBColorChooser();
    }
}
