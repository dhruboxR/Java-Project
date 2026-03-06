package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Employee_info extends JFrame {

    Employee_info() {
        JPanel panel = new JPanel() ;
        panel.setBounds(5,5,990,690);
        panel.setBackground(new Color(245,245,245));
        panel.setLayout(null);
        add(panel) ;

        JTable table = new JTable() ;
        table.setBounds(10,50,980,450);
        table.setBackground(new Color(245,245,245));
        table.setFont(new Font("JetBrains Mono", Font.PLAIN, 14)) ;
        panel.add(table) ;

        // data extraction from my sql
        try {

            conn c = new conn() ;
            String q = "select * from EMP_INFO" ;
            ResultSet resultSet = c.statement.executeQuery(q) ;
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        }catch (Exception e) {
            e.printStackTrace();
        }

        JLabel label1 = new JLabel("NAME") ;
        label1.setBounds(41,11,70,20);
        label1.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label1) ;

        JLabel label2 = new JLabel("AGE") ;
        label2.setBounds(220,11,70,20);
        label2.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label2) ;

        JLabel label3 = new JLabel("PHONE") ;
        label3.setBounds(350,11,70,20);
        label3.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label3) ;

        JLabel label4 = new JLabel("SALARY") ;
        label4.setBounds(520,11,170,20);
        label4.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label4) ;

        JLabel label5 = new JLabel("Gm@il") ;
        label5.setBounds(700,11,170,20);
        label5.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label5) ;

        JLabel label6 = new JLabel("NID NO.") ;
        label6.setBounds(850,11,170,20);
        label6.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        panel.add(label6) ;

        // button
        JButton button = new JButton("BACK");
        button.setBounds(410,500,120,30) ;
        button.setBackground(new Color(142,172,205)) ;
        button.setFont(new Font("JetBrains Mono", Font.BOLD, 20)) ;
        button.setForeground(new Color(22,50,91)) ;
        panel.add(button) ;

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false) ;
            }
        });

        // frame setting
        setUndecorated(true);
        setSize(1000,600);
        setLocation(550,250) ;
        setLayout(null) ;
        setVisible(true);

    }

    public static void main(String[] args) {
        new Employee_info() ;

    }
}
