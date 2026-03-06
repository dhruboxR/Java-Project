package hospital.management.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class Department extends JFrame {

    Department() {

        JPanel panel = new JPanel();
        panel.setBounds(5, 5, 690, 490);
        panel.setLayout(null); // Only use null layout on the panel, not the frame
        panel.setBackground(new Color(245, 245, 245));
        add(panel);

        JTable table = new JTable();
        table.setFont(new Font("JetBrains Mono", Font.PLAIN, 16));

        // Add table to a JScrollPane for better handling of large data
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(10, 60, 670, 300); // Reduce the height of the table
        panel.add(scrollPane);

        JLabel label1 = new JLabel("Department");
        label1.setBounds(100, 15, 155, 30);
        label1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(label1);

        JLabel label2 = new JLabel("Phone Number");
        label2.setBounds(365, 15, 205, 30);
        label2.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        panel.add(label2);

        JButton b1 = new JButton("BACK");
        b1.setBounds(280, 400, 100, 30); // Place button below the table
        b1.setBackground(new Color(142, 172, 205));
        b1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        b1.setForeground(new Color(22, 50, 91));
        panel.add(b1);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false);
            }
        });

        try {
            conn c = new conn();
            String q = "select * from department";
            ResultSet resultSet = c.statement.executeQuery(q);
            table.setModel(DbUtils.resultSetToTableModel(resultSet));

        } catch (Exception e) {
            e.printStackTrace();
        }

        // Frame properties
        setUndecorated(true);
        setSize(700, 500);
        setLocation(550, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close operation for the frame
        setVisible(true);
    }

    public static void main(String[] args) {
        new Department();
    }
}
