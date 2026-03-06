package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class SignUpPage extends JFrame implements ActionListener {

    // Declare fields globally
    JTextField fNameField, lNameField, ageField, usernameField;
    JPasswordField passwordField;
    JButton signUpButton, cancel;
    JRadioButton r1, r2;
    JComboBox<String> dayComboBox, monthComboBox, yearComboBox;

    // Constructor
    SignUpPage() {

        // sign up form label
        JLabel su = new JLabel("SIGN UP FORM");
        su.setBounds(170, 10, 700, 70);
        su.setFont(new Font("JetBrains Mono", Font.BOLD, 50));
        su.setForeground(Color.BLACK);
        add(su);


        // First Name
        JLabel fName = new JLabel("First Name ");
        fName.setBounds(150, 120, 200, 25);
        fName.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        fName.setForeground(Color.BLACK);
        add(fName);
        fNameField = new JTextField();
        fNameField.setBounds(300, 120, 200, 30);
        add(fNameField);

        // Last Name
        JLabel lName = new JLabel("Last Name ");
        lName.setBounds(150, 170, 200, 25);
        lName.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        lName.setForeground(Color.BLACK);
        add(lName);
        lNameField = new JTextField();
        lNameField.setBounds(300, 170, 200, 30);
        add(lNameField);

        // Gender Label
        JLabel gender = new JLabel("GENDER");
        gender.setBounds(180, 220, 200, 25);
        gender.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        gender.setForeground(Color.BLACK);
        add(gender);

        // Male Radio Button
        r1 = new JRadioButton("MALE");
        r1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        r1.setBackground(new Color(57, 153, 24));
        r1.setBounds(300, 220, 100, 30);
        add(r1);

        // Female Radio Button
        r2 = new JRadioButton("FEMALE");
        r2.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        r2.setBackground(new Color(255, 119, 119));
        r2.setBounds(420, 220, 110, 30);
        add(r2);

        // Group the Radio Buttons
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(r1);
        genderGroup.add(r2);

        // Age
        JLabel ageLabel = new JLabel("Age ");
        ageLabel.setBounds(200, 270, 200, 25);
        ageLabel.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        ageLabel.setForeground(Color.BLACK);
        add(ageLabel);
        ageField = new JTextField();
        ageField.setBounds(300, 270, 150, 30);
        add(ageField);

        // Birth Date (Day, Month, Year)
        JLabel birthDateLabel = new JLabel("Birth Date");
        birthDateLabel.setBounds(150, 320, 200, 25);
        birthDateLabel.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        birthDateLabel.setForeground(Color.BLACK);
        add(birthDateLabel);

        // Complete arrays for days, months, and years
        String[] days = new String[31];
        for (int i = 0; i < 31; i++) {
            days[i] = String.valueOf(i + 1);
        }

        String[] months = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};

        // Years starting from 1980 to 2023
        String[] years = new String[44];
        for (int i = 0; i < 44; i++) {
            years[i] = String.valueOf(1980 + i);
        }

        dayComboBox = new JComboBox<>(days);
        dayComboBox.setBounds(300, 320, 50, 30);
        add(dayComboBox);

        monthComboBox = new JComboBox<>(months);
        monthComboBox.setBounds(360, 320, 100, 30);
        add(monthComboBox);

        yearComboBox = new JComboBox<>(years);
        yearComboBox.setBounds(470, 320, 70, 30);
        add(yearComboBox);



        // UserID Label
        JLabel nameLabel = new JLabel("User ID");
        nameLabel.setBounds(170, 400, 300, 30);
        nameLabel.setFont(new Font("JetBrains Mono", Font.BOLD, 25));
        nameLabel.setForeground(Color.BLACK);
        add(nameLabel);
        // Password Label
        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setBounds(170, 450, 300, 30);
        passwordLabel.setFont(new Font("JetBrains Mono", Font.BOLD, 25));
        passwordLabel.setForeground(Color.BLACK);
        add(passwordLabel);
        // Username Field
        usernameField = new JTextField();
        usernameField.setBounds(320, 400, 200, 30);
        usernameField.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        usernameField.setBackground(new Color(227, 254, 247));
        add(usernameField);
        // Password Field
        passwordField = new JPasswordField();
        passwordField.setBounds(320, 450, 200, 30);
        passwordField.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        passwordField.setBackground(new Color(227, 254, 247));
        add(passwordField);



        // Sign-Up Button
        signUpButton = new JButton("Sign Up");
        signUpButton.setBounds(220, 550, 130, 30);
        signUpButton.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        signUpButton.setBackground(new Color(100, 130, 173));
        signUpButton.setForeground(Color.WHITE);
        signUpButton.addActionListener(this);
        add(signUpButton);

        // BACK BUTTON
        cancel = new JButton("CANCEL");
        cancel.setBounds(380, 550, 140, 30);
        cancel.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        cancel.setBackground(new Color(255,102,0));
        cancel.setForeground(Color.WHITE);
        add(cancel) ;
        cancel.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
                new Login() ;
            }
        });

        // JFrame Settings
        getContentPane().setBackground(new Color(135,162,255));
        setSize(800, 800);
        setLocation(520, 200);
        setLayout(null);
        setResizable(false);
        setUndecorated(true);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new SignUpPage();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == signUpButton) {
            String username = usernameField.getText();
            String password = new String(passwordField.getPassword());

            // Validate inputs
            if (username.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Username or Password cannot be empty");
                return;
            }

            // Database connection and user insertion
            try (Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/hospital_management_system", "root", "bandhan2002")) {
                String query = "INSERT INTO login (ID, PW) VALUES (?, ?)";
                try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                    preparedStatement.setString(1, username);
                    preparedStatement.setString(2, password);
                    int rowsAffected = preparedStatement.executeUpdate();

                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(null, "Sign Up Successful");
                        setVisible(false); // Close the sign-up page
                        new Login(); // Show the login page
                    } else {
                        JOptionPane.showMessageDialog(null, "Sign Up Failed");
                    }
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error occurred: " + ex.getMessage());
            }
        }
    }
}
