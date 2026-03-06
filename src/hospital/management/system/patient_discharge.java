package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Date;

public class patient_discharge extends JFrame {

    patient_discharge() {

        // PANEL SETTING
        JPanel panel = new JPanel() ;
        panel.setBounds(5,5,550,500);
        panel.setBackground(new Color(236,255,230));
        panel.setLayout(null);
        add(panel) ;

        // IMAGE
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/discharge.png"));
        Image i1 = imageIcon.getImage().getScaledInstance(600, 550, Image.SCALE_DEFAULT);
        ImageIcon imageIcon1 = new ImageIcon(i1);
        JLabel im = new JLabel(imageIcon1);

        im.setBounds(110, 280, 600, 550);
        panel.add(im);


        JLabel label = new JLabel("DISCHARGE PATIENT") ;
        label.setBounds(200,5,400,50);
        label.setFont(new Font("JetBrains Mono", Font.BOLD, 35));
        label.setForeground(Color.BLACK);
        panel.add(label) ;

        JLabel label1 = new JLabel("Customer ID") ;
        label1.setBounds(30,70,150,20);
        label1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        label1.setForeground(Color.BLACK);
        panel.add(label1) ;

        // DROP DOWN

        Choice choice = new Choice() ;
        choice.setBounds(220,70,240,30) ;
        panel.add(choice) ;

        try{
            conn c = new conn() ;
            ResultSet resultSet = c.statement.executeQuery("select * from patient_info") ;
            while(resultSet.next()) {
                choice.add(resultSet.getString("Number")) ;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        JLabel name = new JLabel("Name") ;
        name.setBounds(30,115,150,30);
        name.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        name.setForeground(Color.BLACK);
        panel.add(name) ;
        // sub - name
        JLabel name1= new JLabel("") ;
        name1.setBounds(225,115,150,30);
        name1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        name1.setForeground(Color.BLACK);
        panel.add(name1) ;

        JLabel label3 = new JLabel("Room Number") ;
        label3.setBounds(30,160,150,20);
        label3.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        label3.setForeground(Color.BLACK);
        panel.add(label3) ;
        // sub - room number
        JLabel label33 = new JLabel("") ;
        label33.setBounds(225,160,150,20);
        label33.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        label33.setForeground(Color.BLACK);
        panel.add(label33) ;

        JLabel label4 = new JLabel("Admit time") ;
        label4.setBounds(30,205,350,20);
        label4.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        label4.setForeground(Color.BLACK);
        panel.add(label4) ;
        // sub - check in
        JLabel label44 = new JLabel("") ;
        label44.setBounds(225,205,350,20);
        label44.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        label44.setForeground(Color.BLACK);
        panel.add(label44) ;

        JLabel label5 = new JLabel("Discharge Time") ;
        label5.setBounds(30,248,200,25);
        label5.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        label5.setForeground(Color.BLACK);
        panel.add(label5) ;

        // BUTTONS

        // check info
        JButton checkInfo = new JButton("CHECK-INFO") ;
        checkInfo.setBounds(30,300,180,30) ;
        checkInfo.setBackground(new Color(244,222,179)) ;
        checkInfo.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        checkInfo.setForeground(new Color(255,102,0)) ;
        panel.add(checkInfo) ;

        checkInfo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c = new conn() ;

                try {
                    ResultSet resultSet = c.statement.executeQuery("select * from patient_info where Number = '"+choice.getSelectedItem()+"' ") ;
                    while (resultSet.next()) {
                        label33.setText(resultSet.getString("Room_number"));
                        label44.setText(resultSet.getString("Time"));
                        name1.setText(resultSet.getString("Name"));
                    }

                } catch(Exception f) {
                    f.printStackTrace();
                }
            }
        });


        // discharge
        JButton discharge = new JButton("DISCHARGE") ;
        discharge.setBounds(250,300,150,30) ;
        discharge.setBackground(new Color(204,224,172)) ;
        discharge.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        discharge.setForeground(new Color(17,117,84)) ;
        panel.add(discharge) ;

        discharge.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                conn c = new conn() ;
                try {
                    c.statement.executeUpdate("delete from patient_info where number = '"+choice.getSelectedItem()+"' ") ;
                    c.statement.executeUpdate("update room set Availability = 'Available' where room_number ='"+label33.getText()+"' ") ;
                    JOptionPane.showMessageDialog(null,"DONE");
                    setVisible(false) ;
                } catch (Exception E) {
                    E.printStackTrace();
                }
            }
        });

        // back
        JButton button = new JButton("BACK") ;
        button.setBounds(450,300,120,30) ;
        button.setBackground(new Color(142,172,205)) ;
        button.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        button.setForeground(Color.BLACK) ;
        panel.add(button) ;

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        Date date = new Date() ;

        JLabel label6 = new JLabel(""+date) ;
        label6.setBounds(225,250,350,20);
        label6.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        label6.setForeground(Color.BLACK);
        panel.add(label6) ;


        // FRAME SETTING
        setUndecorated(true);
        setSize(800, 800);
        setVisible(true);
        setLayout(null);
        setLocation(650,250);

    }

    public static void main(String[] args) {
        new patient_discharge() ;

    }
}
