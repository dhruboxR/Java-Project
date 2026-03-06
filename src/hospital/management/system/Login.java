package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Login extends JFrame implements ActionListener {

    // Declare the text fields globally
    JTextField textField;
    JPasswordField passwordField;
    JButton b1, b2, signUpButton;  // Added the signUpButton

    // Default constructor
    Login() {
        setUndecorated(true);

        // HOSPITAL MANAGEMENT SYSTEM LABEL
        JLabel HMSLabel = new JLabel("HOSPITAL  MANAGEMENT  SYSTEM");
        HMSLabel.setBounds(100, 20, 900, 70);
        HMSLabel.setFont(new Font("Forte", Font.BOLD, 45));
        HMSLabel.setForeground(new Color(41,95,152));
        add(HMSLabel);


        // USER ID LABEL
        JLabel nameLabel = new JLabel("Username");
        nameLabel.setBounds(300, 485, 300, 30);
        nameLabel.setFont(new Font("JetBrains Mono", Font.BOLD, 25));
        nameLabel.setForeground(Color.BLACK);
        add(nameLabel);

        // USER ID TEXT FIELD
        textField = new JTextField();
        textField.setBounds(450, 485, 200, 30);
        textField.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        textField.setBackground(new Color(227, 254, 247));
        add(textField);

        // PASSWORD LABEL
        JLabel password = new JLabel("Password");
        password.setBounds(300, 530, 300, 30);
        password.setFont(new Font("JetBrains Mono", Font.BOLD, 25));
        password.setForeground(Color.BLACK);
        add(password);

        // PASSWORD TEXT FIELD
        passwordField = new JPasswordField();
        passwordField.setBounds(450, 530, 200, 30);
        passwordField.setFont(new Font("JetBrains Mono", Font.PLAIN, 20));
        passwordField.setBackground(new Color(227, 254, 247));
        add(passwordField);

        // LOG-IN BUTTON
        b1 = new JButton("Log-In");
        b1.setBounds(350, 590, 120, 30);
        b1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        b1.setBackground(new Color(255,102,0));
        b1.setForeground(Color.WHITE);
        b1.addActionListener(this);
        add(b1);

        // CANCEL BUTTON
        b2 = new JButton("Cancel");
        b2.setBounds(500, 590, 120, 30);
        b2.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        b2.setBackground(new Color(255,102,0));
        b2.setForeground(Color.WHITE);
        b2.addActionListener(this);
        add(b2);

        // DON'T HAVE AN ACCOUNT ?
        JLabel DHMLabel = new JLabel("REGISTER ?");
        DHMLabel.setBounds(300, 660, 200, 50);
        DHMLabel.setFont(new Font("JetBrains Mono", Font.PLAIN, 25));
        DHMLabel.setForeground(Color.BLACK);
        add(DHMLabel);

        // SIGN-UP BUTTON
        signUpButton = new JButton("Sign Up");
        signUpButton.setBounds(500, 670, 130, 30);  // Adjusted position for Sign Up button
        signUpButton.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        signUpButton.setBackground(new Color(143,209,79));
        signUpButton.setForeground(Color.WHITE);
        signUpButton.addActionListener(this);
        add(signUpButton);  // Added the Sign-Up button to the frame

        // IMAGE ICON add this at the last so that it can't cause overlapping
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/blueDoc.png"));
        Image i1 = imageIcon.getImage().getScaledInstance(1000, 1000, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i1);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(0, 0, 1000, 1000);
        add(label);

        // JFrame Settings
        getContentPane().setBackground(new Color(210,224,251));
        setSize(1000, 900);
        setLocation(520, 120);
        setLayout(null);
        setResizable(false);
        setVisible(true);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new Login();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == b1) {
            try {
                conn c = new conn();
                String user = textField.getText();
                String Pass = new String(passwordField.getPassword());

                String q = "select * from login where ID = '" + user + "' and PW = '" + Pass + "' ";
                ResultSet resultSet = c.statement.executeQuery(q);

                if (resultSet.next()) {
                    new Reception();
                    setVisible(false);
                } else {
                    JOptionPane.showMessageDialog(null, "INVALID ID / PASS");
                }

            } catch (Exception E) {
                E.printStackTrace();
            }
        } else if (e.getSource() == signUpButton) {
            // Open the sign-up page
            new SignUpPage();
            setVisible(false);// Will open the sign-up page
        } else {
            System.exit(100);
        }
    }
}
