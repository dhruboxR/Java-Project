package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.util.Date;

public class NEW_PATIENT extends JFrame implements ActionListener {

    JComboBox comboBox;
    JTextField textFieldNumber, textName, textFieldDisease, textFieldDeposit;
    JRadioButton r1, r2;
    Choice c1;

    JLabel date;

    JButton b1, b2;

    NEW_PATIENT() {

        JPanel panel = new JPanel();
        panel.setBounds(0, 0, 1080, 900); // Adjusted size to fit within frame
        panel.setBackground(new Color(210,224,251));
        panel.setLayout(null);
        add(panel);

        // IMAGE 1
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/pat11.png"));
        Image image = imageIcon.getImage().getScaledInstance(600, 450, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(image);
        JLabel label = new JLabel(imageIcon1);
        label.setBounds(500, 10, 600, 450);
        panel.add(label);

        // IMAGE 2
        ImageIcon imageIcon2 = new ImageIcon(ClassLoader.getSystemResource("icon/pat22.png"));
        Image image1 = imageIcon2.getImage().getScaledInstance(600, 450, Image.SCALE_DEFAULT);
        ImageIcon imageIcon22 = new ImageIcon(image1);
        JLabel label1 = new JLabel(imageIcon22);
        label1.setBounds(500, 350, 600, 450); // Adjusted bounds to fit in frame
        panel.add(label1);

        JLabel labelName = new JLabel("NEW PATIENT FORM");
        labelName.setBounds(250, 5, 800, 70);
        labelName.setFont(new Font("JetBrains Mono", Font.BOLD, 50));
        panel.add(labelName);

        JLabel labelID = new JLabel("ID : ");
        labelID.setBounds(50, 100, 800, 70);
        labelID.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(labelID);

        comboBox = new JComboBox(new String[] {"NID Card", "Birth Certificate", "Driving Licence"}) ;
        comboBox.setBounds(250,120,240,30) ;
        comboBox.setBackground(new Color(103,125,106));
        comboBox.setForeground(Color.WHITE);
        comboBox.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(comboBox) ;

        //  NUMBER
        JLabel labelNumber = new JLabel("Number: ");
        labelNumber.setBounds(50, 160, 800, 70);
        labelNumber.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(labelNumber);

        textFieldNumber = new JTextField() ;
        textFieldNumber.setBounds(250,180,250,30);
        textFieldNumber.setFont(new Font("JetBrains Mono", Font.PLAIN, 17));
        panel.add(textFieldNumber) ;

        // NAME
        JLabel labelName1 = new JLabel("Name: ");
        labelName1.setBounds(50, 210, 800, 70);
        labelName1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(labelName1);

        textName = new JTextField() ;
        textName.setBounds(250,230,250,30);
        textName.setFont(new Font("JetBrains Mono", Font.PLAIN, 17));
        panel.add(textName) ;

        // GENDER
        JLabel labelGender = new JLabel("Gender: ");
        labelGender.setBounds(50, 260, 800, 70);
        labelGender.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(labelGender);

        // MALE
        r1 = new JRadioButton("MALE") ;
        r1.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        r1.setBackground(new Color(57,153,24));
        r1.setBounds(250,280,100,30) ;
        panel.add(r1) ;

        // FE-MALE
        r2 = new JRadioButton("FEMALE") ;
        r2.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        r2.setBackground(new Color(255,119,119));
        r2.setBounds(380,280,110,30) ;
        panel.add(r2) ;

        // DISEASE
        JLabel labelDisease = new JLabel("Disease: ");
        labelDisease.setBounds(50, 310, 800, 70);
        labelDisease.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(labelDisease);

        textFieldDisease = new JTextField() ;
        textFieldDisease.setBounds(250,330,250,30);
        textFieldDisease.setFont(new Font("JetBrains Mono", Font.BOLD, 17));
        panel.add(textFieldDisease) ;

        // ROOM
        JLabel labelRoom = new JLabel("Room: ");
        labelRoom.setBounds(50, 480, 150, 30);
        labelRoom.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(labelRoom);

        c1 = new Choice();

        // setting up the connection with mySQL
        try {
            conn c = new conn() ;
            ResultSet resultSet = c.statement.executeQuery("select * from Room") ;

            while(resultSet.next()) {
                c1.add(resultSet.getString("room_number")) ;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        c1.setBounds(250, 480, 250, 30); // Adjust bounds
        c1.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        c1.setForeground(Color.BLACK);
        c1.setBackground(new Color(126,172,181)) ;
        panel.add(c1) ;

        // TIME
        JLabel labelDate = new JLabel("TIME : ");
        labelDate.setBounds(50, 365, 800, 70);
        labelDate.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(labelDate);

        Date date1 = new Date() ;
        date = new JLabel(""+date1) ;
        date.setBounds(150,380,500,40) ;
        date.setForeground(new Color(85,103,156));
        date.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(date) ;

        // DEPOSIT
        JLabel labelDeposit = new JLabel("Deposit: ");
        labelDeposit.setBounds(50, 415, 500, 70);
        labelDeposit.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(labelDeposit);

        textFieldDeposit = new JTextField() ;
        textFieldDeposit.setBounds(250,435,250,30);
        textFieldDeposit.setFont(new Font("JetBrains Mono", Font.PLAIN, 17));
        panel.add(textFieldDeposit) ;

        b1 = new JButton("ADD") ;
        b1.setBounds(200,600,120,30) ;
        b1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        b1.setForeground(new Color(0,113,45));
        b1.setBackground(Color.WHITE) ;
        b1.addActionListener(this);
        panel.add(b1) ;

        b2 = new JButton("CANCEL") ;
        b2.setBounds(400,600,120,30) ;
        b2.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        b2.setForeground(new Color(255,145,0));
        b2.setBackground(Color.WHITE) ;
        b2.addActionListener(this);
        panel.add(b2) ;


        setUndecorated(true);
        setSize(1080, 800);
        setLayout(null);
        setLocation(550, 250);
        setVisible(true);
    }

    public static void main(String[] args) {
        new NEW_PATIENT();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if(e.getSource() == b1) {
            conn c = new conn() ;
            String radioBTN = null ;

            if(r1.isSelected()) {
                radioBTN = "Male" ;
            } else if(r2.isSelected()) {
                radioBTN = "Female" ;
            }

            //  EXTRACT DATA FROM THE ADD NEW PATIENT FORM
            String s1 = (String) comboBox.getSelectedItem() ;
            String s2 = textFieldNumber.getText() ;
            String s3 = textName.getText() ;
            String s4 = radioBTN ;
            String s5 = textFieldDisease.getText() ;
            String s6 = c1.getSelectedItem() ;
            String s7 = date.getText() ;
            String s8 = textFieldDeposit.getText() ;

            // Field validation: Check if required fields are empty
            if (s2.isEmpty() || s3.isEmpty() || s5.isEmpty() || s8.isEmpty()) {
                JOptionPane.showMessageDialog(null, "All fields must be filled");
                return;
            }

            // Store the data in the database
            try{
                String q = "insert into Patient_info values ('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"')" ;
                String q1 = "update room set Availability = 'Occupied' where room_number = '" + s6 + "'";
                c.statement.executeUpdate(q) ;
                c.statement.executeUpdate(q1) ;
                JOptionPane.showMessageDialog(null, "Added Successfully");

                setVisible(false);

            } catch (Exception E){
                E.printStackTrace();
            }

        } else if (e.getSource() == b2) {
            // Confirmation dialog for cancel
            int response = JOptionPane.showConfirmDialog(null, "Are you sure you want to cancel?", "Cancel Confirmation", JOptionPane.YES_NO_OPTION);
            if (response == JOptionPane.YES_OPTION) {
                setVisible(false);
            }
        }
    }
}
