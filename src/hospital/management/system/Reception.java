package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Reception extends JFrame{

    Reception(){

        // add elements MAIN PANEL
        JPanel panel = new JPanel() ;
        panel.setLayout(null);
        panel.setBounds(0,160,1525,670);
        panel.setBackground(new Color(210,224,251));
        add(panel) ;

        setUndecorated(true);
        setSize(1950,1090) ;
        getContentPane().setBackground(Color.WHITE);

        setVisible(true);

        // IMAGE
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/docC.png")) ;
        Image image = i1.getImage().getScaledInstance(500,400, Image.SCALE_DEFAULT) ;
        ImageIcon i2 = new ImageIcon(image) ;
        JLabel label = new JLabel(i2) ;
        label.setBounds(5,0,500,500);
        panel.add(label) ;  // adding label to the panel
        // IMAGE 11
        ImageIcon i11 = new ImageIcon(ClassLoader.getSystemResource("icon/mh.png")) ;
        Image image1 = i11.getImage().getScaledInstance(500,500, Image.SCALE_DEFAULT) ;
        ImageIcon i22 = new ImageIcon(image1) ;
        JLabel label1 = new JLabel(i22) ;
        label1.setBounds(5,520,500,500);
        panel.add(label1) ;  // adding label1 to the panel
        // IMAGE HB
        ImageIcon hb = new ImageIcon(ClassLoader.getSystemResource("icon/hB.png")) ;
        Image hb1 = hb.getImage().getScaledInstance(700,600, Image.SCALE_DEFAULT) ;
        ImageIcon hb2 = new ImageIcon(hb1) ;
        JLabel hbl = new JLabel(hb2) ;
        hbl.setBounds(1400,10,700,600);
        panel.add(hbl) ;


        // set the window to full screen
        setExtendedState(JFrame.MAXIMIZED_BOTH) ;


        // BUTTON [ btn1 ] - ADD PATIENT
        JButton btn1 = new JButton("Add Patient") ;
        btn1.setBounds(550,30,200,40) ;
        btn1.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn1.setBackground(new Color(72,207,203));
        panel.add(btn1) ;
        btn1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new NEW_PATIENT() ;
            }
        });

        // BUTTON [ btn2 ] - ROOM
        JButton btn2 = new JButton("Room") ;
        btn2.setBounds(550,90,200,40) ;
        btn2.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn2.setBackground(new Color(72,207,203));
        panel.add(btn2) ;
        btn2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Room() ;
            }
        });

        // BUTTON [ btn3 ] - DEPARTMENT
        JButton btn3 = new JButton("Department") ;
        btn3.setBounds(550,150,200,40) ;
        btn3.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn3.setBackground(new Color(72,207,203));
        panel.add(btn3) ;
        btn3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Department() ;
            }
        });

        // BUTTON [ btn4 ] - EMPLOYEE INFO
        JButton btn4 = new JButton("Employee Info") ;
        btn4.setBounds(800,30,250,40) ;
        btn4.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn4.setBackground(new Color(72,207,203));
        panel.add(btn4) ;
        btn4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new Employee_info() ;
            }
        });

        // BUTTON [ btn5 ] - PATIENT INFO
        JButton btn5 = new JButton("Patient Info") ;
        btn5.setBounds(800,90,250,40) ;
        btn5.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn5.setBackground(new Color(72,207,203));
        panel.add(btn5) ;
        btn5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new All_Patient_Info();
            }
        });

        // BUTTON [ btn6 ] - DISCHARGE PATIENT
        JButton btn6 = new JButton("Discharge Patient") ;
        btn6.setBounds(800,150,250,40) ;
        btn6.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn6.setBackground(new Color(72,207,203));
        panel.add(btn6) ;
        btn6.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new patient_discharge() ;
            }
        });

        // BUTTON [ btn7 ] - UPDATE DETAILS
        JButton btn7 = new JButton("Update Details") ;
        btn7.setBounds(1100,30,250,40) ;
        btn7.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn7.setBackground(new Color(72,207,203));
        panel.add(btn7) ;
        btn7.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new update_patient_details() ;
            }
        });

        // BUTTON [ btn8 ] - HOSPITAL AMBULANCE
        JButton btn8 = new JButton("Ambulance Service") ;
        btn8.setBounds(1100,90,250,40) ;
        btn8.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn8.setBackground(new Color(72,207,203));
        panel.add(btn8) ;
        btn8.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                new ambulance() ;
            }
        });


        // BUTTON [ btn10 ] - LOGOUT
        JButton btn9 = new JButton("LOG-OUT") ;
        btn9.setBounds(1100,150,250,40) ;
        btn9.setFont(new Font("JetBrains Mono", Font.BOLD, 20));
        btn9.setBackground(new Color(249,228,0));
        panel.add(btn9) ;
        btn9.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setVisible(false) ;
                new Login() ;
            }
        });

    }

    public static void main(String[] args) {
        new Reception() ;
    }

}
