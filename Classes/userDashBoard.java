package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class userDashBoard extends JFrame
{
	
           JFrame f;
           JLabel label1, usL;
           JButton hlthB,vgB,sckB,hlthPB,vgPB,sckPB,bkB;
	       JPanel panel;
		   ImageIcon bg1,bg2,bg3,bg4,bg5;

     public userDashBoard(String textField1)
    {
		
		
		 this.setTitle("Items");
         this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         this.setLayout(null);
         this.setSize(750, 600);
         this.setResizable(false);
         this.setLocationRelativeTo(null);
         this.setVisible(true);
    
         panel = new JPanel();
         panel.setLayout(null);
         panel.setBackground(Color.decode("#DBDFAA"));
         panel.setBounds(0, 0, 750, 600);
         panel.setVisible(true);
         this.add(panel);
		 
		 bg1 = new ImageIcon("image/1.jpg");
         label1 = new JLabel(bg1);
         label1.setVisible(true);
         label1.setBounds(0, 0, 450, 600);
         label1.setLayout(null);
         panel.add(label1);
		 
        // f=new JFrame("Items");
         usL= new JLabel("User :" + " " + textField1);
         bkB=new JButton("Back");
         hlthB=new JButton("Health & Beauty");
		 bg2 = new ImageIcon("image/2.jpg");
         hlthPB=new JButton(bg2);
         vgB=new JButton("Vegetables ");
		 bg3 = new ImageIcon("image/3.jpg");
         vgPB=new JButton( bg3);
         sckB=new JButton("Snacks ");
		 bg4 = new ImageIcon("image/4.jpg");
         sckPB=new JButton(bg4);

         usL.setBounds(15,15,100,30);
         bkB.setBounds(15,515,100,25);
         hlthB.setBounds(515,150,150,25);
         hlthPB.setBounds(490,35,200,100);
         vgB.setBounds(515,330,150,25);
         vgPB.setBounds(490,215,200,100);
         sckB.setBounds(515,510,150,25);
         sckPB.setBounds(490,395,200,100);
		  

		
		 panel.add(usL);
         panel.add(bkB);
         panel.add(hlthB);
         panel.add(hlthPB);
         panel.add(vgB);
         panel.add(vgPB);
         panel.add(sckB);
         panel.add(sckPB);
		

       /* f.setSize(800,500);
        f.setVisible(true);
        f.setLayout(null);
        f.setLocationRelativeTo(null);


        f.add(usL);
        f.add(bkB);
        f.add(hlthB);
        f.add(hlthPB);
       f.add(vgB);
       f.add(vgPB);
       f.add(sckB);
       f.add(sckPB);*/


       bkB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                f.setVisible(false);
                new Login();

            }
        });
        vgB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                f.setVisible(false);
                new Food(textField1);

            }
        });
        vgPB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                f.setVisible(false);
                new Food(textField1);

            }
        });
        hlthB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                f.setVisible(false);
                new Heath_and_Beauty(textField1);

            }
        });
        hlthPB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                f.setVisible(false);
                new Heath_and_Beauty(textField1);

            }
        });
         sckB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                f.setVisible(false);

            }
        });
         sckPB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                f.setVisible(false);

            }
        });


    }
}
