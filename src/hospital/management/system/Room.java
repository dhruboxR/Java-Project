package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Room extends JFrame {

    JTable table ;

    Room() {


        JPanel panel = new JPanel() ;
        panel.setBounds(5,5,890,590) ;
        panel.setBackground(Color.WHITE) ;
        panel.setLayout(null);
        add(panel) ;

        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/roomm.png")) ;
        Image image = imageIcon.getImage().getScaledInstance(300,300,Image.SCALE_DEFAULT) ;
        ImageIcon imageIcon1 = new ImageIcon(image) ;
        JLabel label = new JLabel(imageIcon1) ;
        label.setBounds(550,250,300,300) ;
        panel.add(label) ;


        table = new JTable();
        table.setBounds(10,50,500,400) ;
        table.setFont(new Font("JetBrains Mono", Font.PLAIN, 15)) ;
        table.setBackground(Color.WHITE);
        panel.add(table) ;

        try{

            conn c = new conn();
            String q = "select * from room";
            ResultSet resultSet = c.statement.executeQuery(q) ;
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch(Exception e) {
            e.printStackTrace();
        }

        JLabel label1 = new JLabel("Room No.") ;
        label1.setBounds(12,15,80,15);
        label1.setFont(new Font("JetBrains Mono", Font.BOLD, 15)) ;
        panel.add(label1) ;

        JLabel label2 = new JLabel("Availability") ;
        label2.setBounds(135,15,120,15);
        label2.setFont(new Font("JetBrains Mono", Font.BOLD, 15)) ;
        panel.add(label2) ;

        JLabel label3 = new JLabel("Price") ;
        label3.setBounds(285,15,120,15);
        label3.setFont(new Font("JetBrains Mono", Font.BOLD, 15)) ;
        panel.add(label3) ;

        JLabel label4 = new JLabel("Bed Type") ;
        label4.setBounds(400,15,120,15);
        label4.setFont(new Font("JetBrains Mono", Font.BOLD, 15)) ;
        panel.add(label4) ;

        JButton back = new JButton("Back") ;
        back.setBounds(200,500,120,30) ;
        back.setBackground(new Color(142,172,205)) ;
        back.setFont(new Font("JetBrains Mono", Font.BOLD, 15)) ;
        back.setForeground(new Color(22,50,91)) ;
        panel.add(back) ;

        back.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false) ;
            }
        }) ;


        setUndecorated(true);
        setSize(900,600) ;
        setLayout(null);
        setLocation(550, 250);
        setVisible(true) ;
    }

    public static void main(String[] args) {

        new Room() ;

    }
}
