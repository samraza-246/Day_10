import javax.swing.*;

public class RegistrationForm {
    public static void main(String[] args) {
        // Create frame
        JFrame frame = new JFrame("Registration Form");
        frame.setSize(500, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);

        // Label
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 30);
        frame.add(nameLabel);

        // Textbox
        JTextField nameField = new JTextField();
        nameField.setBounds(150, 50, 200, 30);
        frame.add(nameField);

        // Text Area
        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(50, 100, 100, 30);
        frame.add(addressLabel);

        JTextArea addressArea = new JTextArea();
        addressArea.setBounds(150, 100, 200, 60);
        frame.add(addressArea);

        // Checkbox
        JCheckBox termsCheck = new JCheckBox("I accept the terms & conditions");
        termsCheck.setBounds(50, 180, 300, 30);
        frame.add(termsCheck);

        // Radio Buttons
        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 220, 100, 30);
        frame.add(genderLabel);

        JRadioButton male = new JRadioButton("Male");
        male.setBounds(150, 220, 80, 30);
        JRadioButton female = new JRadioButton("Female");
        female.setBounds(230, 220, 80, 30);

        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(male);
        genderGroup.add(female);

        frame.add(male);
        frame.add(female);

        // Button
        JButton submitButton = new JButton("Submit");
        submitButton.setBounds(150, 270, 100, 40);
        frame.add(submitButton);

        // Image
        ImageIcon icon = new ImageIcon("profile.png"); // Place an image file in project folder
        JLabel imageLabel = new JLabel(icon);
        imageLabel.setBounds(370, 50, 100, 100);
        frame.add(imageLabel);

        // Make frame visible
        frame.setVisible(true);
    }
}
