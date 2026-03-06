package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class All_Patient_Info extends JFrame {

    All_Patient_Info() {

        JPanel panel = new JPanel() ;
        panel.setBounds(5,5,1200,590);
        panel.setLayout(null) ;
        add(panel) ;

        JTable table = new JTable() ;
        table.setBounds(10,30,1000,450);
        table.setBackground(new Color(245,245,245));
        table.setFont(new Font("JetBrains Mono", Font.PLAIN, 15)) ;
        panel.add(table) ;

        // extract data from database and add to table [ connection with mySQL ]
        try{
            conn c = new conn() ;  // setting the connection
            String q = "select * from patient_info" ;   // selecting the query from mysql
            ResultSet resultSet = c.statement.executeQuery(q) ;
            table.setModel(DbUtils.resultSetToTableModel(resultSet)) ;

        }catch(Exception e) {
            e.printStackTrace();
        }

        JLabel label1 = new JLabel("ID") ;
        label1.setBounds(15,0,100,30) ;
        label1.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label1) ;

        JLabel label2 = new JLabel("Number") ;
        label2.setBounds(140,0,100,30) ;
        label2.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label2) ;

        JLabel label3 = new JLabel("Name") ;
        label3.setBounds(270,0,100,30) ;
        label3.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label3) ;

        JLabel label4 = new JLabel("Gender") ;
        label4.setBounds(395,0,100,30) ;
        label4.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label4) ;

        JLabel label5 = new JLabel("Disease") ;
        label5.setBounds(520,0,100,30) ;
        label5.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label5) ;

        JLabel label6 = new JLabel("Room") ;
        label6.setBounds(650,0,100,30) ;
        label6.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label6) ;

        JLabel label7 = new JLabel("Date") ;
        label7.setBounds(780,0,100,30) ;
        label7.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label7) ;

        JLabel label8 = new JLabel("Deposit") ;
        label8.setBounds(900,0,100,30) ;
        label8.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label8) ;

        JButton button = new JButton("BACK") ;
        button.setBounds(410,510,120,30) ;
        button.setBackground(new Color(142,172,205)) ;
        button.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        button.setForeground(new Color(22,50,91)) ;
        panel.add(button) ;

        // the action that the button will perform
        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false) ;
            }
        });

        // frame setting
        setUndecorated(true);
        setSize(1050,600) ;
        setLayout(null) ;
        setLocation(550,250) ;
        setVisible(true) ;

    }

    public static void main(String[] args) {

        new All_Patient_Info() ;
    }
}
