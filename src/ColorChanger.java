import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorChanger extends JFrame implements ActionListener {
    private JList<String> colorList;
    private JButton btnChange;
    private JPanel panel;

    public ColorChanger() {
        // Frame setup
        setTitle("Color Changer");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        // Panel
        panel = new JPanel();
        panel.setBounds(50, 50, 300, 150);
        panel.setBackground(Color.WHITE);
        add(panel);

        // List Box with color names
        String[] colors = {"Red", "Green", "Blue", "Yellow"};
        colorList = new JList<>(colors);
        colorList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(colorList);
        scrollPane.setBounds(50, 210, 100, 60);
        add(scrollPane);

        // Button
        btnChange = new JButton("Change Color");
        btnChange.setBounds(200, 220, 150, 30);
        btnChange.addActionListener(this);
        add(btnChange);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String selectedColor = colorList.getSelectedValue();
        if (selectedColor != null) {
            switch (selectedColor) {
                case "Red":
                    panel.setBackground(Color.RED);
                    break;
                case "Green":
                    panel.setBackground(Color.GREEN);
                    break;
                case "Blue":
                    panel.setBackground(Color.BLUE);
                    break;
                case "Yellow":
                    panel.setBackground(Color.YELLOW);
                    break;
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a color!");
        }
    }

    public static void main(String[] args) {
        new ColorChanger();
    }
}
