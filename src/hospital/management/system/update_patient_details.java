package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class update_patient_details extends JFrame {

    update_patient_details() {

        // PANEL SETTING
        JPanel panel = new JPanel() ;
        panel.setBounds(5,5,950,600);
        panel.setBackground(new Color(236,255,230));
        panel.setLayout(null);
        add(panel) ;

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/updated.png")) ;
        Image image = imageIcon.getImage().getScaledInstance(400,400,Image.SCALE_DEFAULT) ;
        ImageIcon imageIcon1 = new ImageIcon(image) ;
        JLabel label = new JLabel(imageIcon1) ;
        label.setBounds(500,60,400,400);
        panel.add(label) ;

        // update patient details
        JLabel label1 = new JLabel("UPDATE PATIENT DETAILS") ;
        label1.setBounds(80,15,450,35) ;
        label1.setFont(new Font("JetBrains Mono", Font.BOLD, 30)) ;
        label1.setForeground(Color.BLACK);
        panel.add(label1) ;

        // name
        JLabel label2 = new JLabel("Name") ;
        label2.setBounds(30,70,100,30) ;
        label2.setFont(new Font("JetBrains Mono", Font.PLAIN, 20)) ;
        label2.setForeground(Color.BLACK);
        panel.add(label2) ;

        Choice choice = new Choice() ;
        choice.setBounds(200,75,140,30);
        panel.add(choice) ;

        try{
            conn c = new conn() ;
            ResultSet resultSet = c.statement.executeQuery("select * from patient_info") ;
            while(resultSet.next()) {
                choice.add(resultSet.getString("Name")) ;
            }

        }catch(Exception e) {
            e.printStackTrace();
        }

        // Room no
        JLabel label3 = new JLabel("Room No.") ;
        label3.setBounds(30,110,100,30) ;
        label3.setFont(new Font("JetBrains Mono", Font.PLAIN, 20)) ;
        label3.setForeground(Color.BLACK);
        panel.add(label3) ;

        JTextField textFieldr = new JTextField() ;
        textFieldr.setBounds(200,115,140,25);
        panel.add(textFieldr) ;

        // admit time
        JLabel label4 = new JLabel("Admit Time") ;
        label4.setBounds(30,155,150,30) ;
        label4.setFont(new Font("JetBrains Mono", Font.PLAIN, 20)) ;
        label4.setForeground(Color.BLACK);
        panel.add(label4) ;

        JTextField textFieldInTime = new JTextField() ;
        textFieldInTime.setBounds(200,160,140,25);
        panel.add(textFieldInTime) ;

        // DEPOSIT
        JLabel label5 = new JLabel("Deposit") ;
        label5.setBounds(30,200,150,30) ;
        label5.setFont(new Font("JetBrains Mono", Font.PLAIN, 20)) ;
        label5.setForeground(Color.BLACK);
        panel.add(label5) ;

        JTextField textFieldDeposit = new JTextField() ;
        textFieldDeposit.setBounds(200,205,140,25);
        panel.add(textFieldDeposit) ;

        // DUE AMOUNT
        JLabel label6 = new JLabel("Due Amount") ;
        label6.setBounds(30,245,150,30) ;
        label6.setFont(new Font("JetBrains Mono", Font.PLAIN, 20)) ;
        label6.setForeground(Color.BLACK);
        panel.add(label6) ;

        JTextField textFieldDue = new JTextField() ;
        textFieldDue.setBounds(200,250,140,25);
        panel.add(textFieldDue) ;

        // BUTTON -  CHECK
        JButton check = new JButton("CHECK") ;
        check.setBounds(50,380,120,25);
        check.setBackground(new Color(244,222,179)) ;
        check.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        check.setForeground(new Color(255,102,0)) ;
        panel.add(check) ;

        check.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String id = choice.getSelectedItem() ;
                String q = "select * from patient_info where Name = '"+id+"'" ;
                try{
                    conn c = new conn() ;
                    ResultSet resultSet = c.statement.executeQuery(q);
                    while(resultSet.next()) {
                        textFieldr.setText(resultSet.getString("Room_number"));
                        textFieldInTime.setText(resultSet.getString("Time"));
                        textFieldDeposit.setText(resultSet.getString("Deposit"));
                    }

                    ResultSet resultSet1 = c.statement.executeQuery("select * from room where Room_number = '"+textFieldr.getText()+"'") ;
                    while(resultSet1.next()) {
                        String price = resultSet1.getString("Price") ;
                        int amountPaid = Integer.parseInt(price) - Integer.parseInt(textFieldDeposit.getText()) ;
                        textFieldDue.setText(""+amountPaid);
                    }

                }catch(Exception E) {
                    E.printStackTrace();
                }
            }
        });

        // BUTTON -  UPDATE
        JButton update = new JButton("UPDATE") ;
        update.setBounds(180,380,120,25);
        update.setBackground(new Color(244,222,179)) ;
        update.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        update.setForeground(new Color(255,102,0)) ;
        panel.add(update) ;

        update.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try{
                    conn c = new conn() ;
                    String q = choice.getSelectedItem() ;
                    String room = textFieldr.getText() ;
                    String time = textFieldInTime.getText() ;
                    String amount = textFieldDeposit.getText() ;
                    c.statement.executeUpdate("update patient_info set Room_number = '"+room+"',Time = '"+time+"',Deposit = '"+amount+"' where Name ='"+q+"' ") ;
                    JOptionPane.showMessageDialog(null,"Updated Successfully");


                }catch(Exception E) {
                    E.printStackTrace();
                }
            }
        });

        // BACK
        JButton back = new JButton("BACK") ;
        back.setBounds(310,380,120,25);
        back.setBackground(new Color(244,222,179)) ;
        back.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        back.setForeground(new Color(255,102,0)) ;
        panel.add(back) ;

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });


        // frame setting
        setUndecorated(true);
        setSize(950,600);
        setLayout(null);
        setLocation(550,250) ;
        setVisible(true);


    }


    public static void main(String[] args) {
        new update_patient_details() ;
    }
}
