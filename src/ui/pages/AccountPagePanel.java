package ui.pages;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class AccountPagePanel extends JPanel {

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField emailField;
    private JTextField phoneField;
    private JButton editButton;

    public AccountPagePanel() {
        setLayout(new GridBagLayout()); // center everything
        setBackground(Color.decode("#F5F0EA"));

        // Main container panel
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setBackground(Color.decode("#AC7F5E"));
        container.setBorder(new EmptyBorder(50, 80, 50, 80));
        container.setMaximumSize(new Dimension(700, 550));
        container.setAlignmentX(CENTER_ALIGNMENT);

        // Page title
        JLabel pageTitle = new JLabel("My Account");
        pageTitle.setFont(new Font("Serif", Font.BOLD, 32));
        pageTitle.setForeground(Color.decode("#4B330B"));
        pageTitle.setAlignmentX(CENTER_ALIGNMENT);
        container.add(pageTitle);
        container.add(Box.createRigidArea(new Dimension(0, 30)));

        // Form title
        JLabel formTitle = new JLabel("Personal Information");
        formTitle.setForeground(Color.WHITE);
        formTitle.setFont(new Font("Serif", Font.BOLD, 26));
        formTitle.setAlignmentX(CENTER_ALIGNMENT);
        container.add(formTitle);
        container.add(Box.createRigidArea(new Dimension(0, 25)));

        // Fields (all read-only initially)
        firstNameField = createField("First Name", "John");
        lastNameField = createField("Last Name", "Doe");
        emailField = createField("Email", "john@example.com");
        phoneField = createField("Phone Number", "+213 123 456 789");

        container.add(firstNameField);
        container.add(Box.createRigidArea(new Dimension(0, 20)));
        container.add(lastNameField);
        container.add(Box.createRigidArea(new Dimension(0, 20)));
        container.add(emailField);
        container.add(Box.createRigidArea(new Dimension(0, 20)));
        container.add(phoneField);
        container.add(Box.createRigidArea(new Dimension(0, 35)));

        // Edit / Save button
        editButton = new JButton("Edit Info");
        editButton.setFont(new Font("Serif", Font.BOLD, 18));
        editButton.setBackground(Color.decode("#C8A263"));
        editButton.setForeground(Color.WHITE);
        editButton.setFocusPainted(false);
        editButton.setAlignmentX(CENTER_ALIGNMENT);

        // Button toggles editable mode
        editButton.addActionListener(e -> toggleEditMode());

        container.add(editButton);

        add(container);
    }

    private JTextField createField(String label, String text) {
        JTextField field = new JTextField(text);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 45));
        field.setBorder(BorderFactory.createTitledBorder(label));
        field.setEditable(false); // read-only initially
        field.setFont(new Font("Serif", Font.PLAIN, 16));
        return field;
    }

    private void toggleEditMode() {
        boolean editable = !firstNameField.isEditable(); // toggle
        firstNameField.setEditable(editable);
        lastNameField.setEditable(editable);
        emailField.setEditable(editable);
        phoneField.setEditable(editable);

        editButton.setText(editable ? "Save Info" : "Edit Info");

        if (!editable) {
            // Save logic (optional)
            JOptionPane.showMessageDialog(this, "Information saved successfully!");
        }
    }
}
