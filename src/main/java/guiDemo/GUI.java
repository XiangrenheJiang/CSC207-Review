package guiDemo;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GUI {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("My First Application");
            frame.setMinimumSize(new java.awt.Dimension(500, 500));
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.pack();
            frame.setVisible(true);

            JLabel firstNameLabel =  new JLabel("First Name:");
            JLabel lastNameLabel = new JLabel("Last Name:");

            JTextField firstNameField = new JTextField(10);
            JTextField lastNameField = new JTextField(10);

            JButton submit = new JButton("Submit");
            JButton cancel = new JButton("cancel");

            submit.addActionListener(new ActionListener() {

                public void actionPerformed(ActionEvent e) {
                    String firstName = firstNameField.getText();
                    String lastName = lastNameField.getText();
                    JOptionPane.showMessageDialog(null, "Hello " + firstName + " " + lastName + " 认证:小狗");
                }
            });

            JPanel firstNamePanel = new JPanel();
            firstNamePanel.add(firstNameLabel);
            firstNamePanel.add(firstNameField);

            JPanel lastNamePanel = new JPanel();
            lastNamePanel.add(lastNameLabel);
            lastNamePanel.add(lastNameField);

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(submit);
            buttonPanel.add(cancel);

            JPanel mainPanel = new JPanel();
            mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
            mainPanel.add(firstNamePanel);
            mainPanel.add(lastNamePanel);
            mainPanel.add(buttonPanel);

            frame.setContentPane(mainPanel);
            });
        }
    }
