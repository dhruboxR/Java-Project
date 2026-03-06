package hospital.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ambulance extends JFrame {

    ambulance() {
        setUndecorated(true);

        // panel setting
        JPanel panel = new JPanel() ;
        panel.setBounds(0,0,800,800) ;
        panel.setBackground(new Color(122,178,178)) ; // panel background color
        panel.setLayout(null) ;
        add(panel) ;


        // label setting
        JLabel label1 = new JLabel("AIUB Ambulance Service") ;
        label1.setBounds(180,30,400,30) ;
        label1.setFont(new Font("JetBrains Mono", Font.BOLD, 25)) ;
        label1.setForeground(Color.BLACK);
        panel.add(label1) ;
        // number label
        JLabel label2 = new JLabel("contact : 01756321479") ;
        label2.setBounds(205,70,400,30) ;
        label2.setFont(new Font("JetBrains Mono", Font.BOLD, 25)) ;
        label2.setForeground(Color.BLACK);
        panel.add(label2) ;

        // label setting
        JLabel label3 = new JLabel("Prime Ambulance Service") ;
        label3.setBounds(190,130,400,30) ;
        label3.setFont(new Font("JetBrains Mono", Font.BOLD, 25)) ;
        label3.setForeground(Color.BLACK);
        panel.add(label3) ;
        // number label
        JLabel label4 = new JLabel("contact : 01766391234") ;
        label4.setBounds(205,170,400,30) ;
        label4.setFont(new Font("JetBrains Mono", Font.BOLD, 25)) ;
        label4.setForeground(Color.BLACK);
        panel.add(label4) ;

        // label setting
        JLabel label5 = new JLabel("B42 Ambulance Service") ;
        label5.setBounds(205,230,400,30) ;
        label5.setFont(new Font("JetBrains Mono", Font.BOLD, 25)) ;
        label5.setForeground(Color.BLACK);
        panel.add(label5) ;
        // number label
        JLabel label6 = new JLabel("contact : 01766391234") ;
        label6.setBounds(205,270,400,30) ;
        label6.setFont(new Font("JetBrains Mono", Font.BOLD, 25)) ;
        label6.setForeground(Color.BLACK);
        panel.add(label6) ;


        // image
        ImageIcon imageIcon = new ImageIcon(ClassLoader.getSystemResource("icon/ambulance-concept.png")) ;
        Image i1 = imageIcon.getImage().getScaledInstance(700,680,Image.SCALE_DEFAULT) ;
        ImageIcon imageIcon1 = new ImageIcon(i1) ;
        JLabel im = new JLabel(imageIcon1) ;

        im.setBounds(70,290,700,680) ;
        panel.add(im) ;

        // BUTTON
        // BACK
        JButton back = new JButton("BACK") ;
        back.setBounds(310,380,120,25);
        back.setBackground(Color.BLACK) ;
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
        setSize(800,800) ;
        setVisible(true);
        setLayout(null) ;
        setResizable(false);
        setLocation(650,250) ;
    }


    public static void main(String[] args) {
        new ambulance() ;
    }
}
