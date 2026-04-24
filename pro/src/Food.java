import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Color;
import java.awt.Font;
import java.util.*;
import java.awt.Cursor;
public class Food {
    JFrame f;
    JLabel label1, label2, label3, label4, ll3;
    JLabel cL, qntL, csdL, qntL2, ckL, qntL3,biscL,qntL4,nodL,qntL5,chocL,qntL6,cofL,qntL7,soupL,qntL8, l7, l8, bl4;
    JButton cP, payB, csdP, ckP,biscP,nodP,chocP,cofP,soupP ,p5, p6, p7, p8;
    //JButton cB, csdB,ckB,biscB,nodB,chocB,cofB,soupB, b4, b5, b6, b7, b8, b9, b10, b11;
    private JCheckBox cC, csdC, ckC,biscC,nodC,chocC,cofC,soupC;

    ImageIcon i1;
    private JComboBox<String> z;
    private JComboBox<String> y;
    private JComboBox<String> x;
    private JComboBox<String> p;
    private JComboBox<String> q;
    private JComboBox<String> r;
    private JComboBox<String> s;
    private JComboBox<String> t;

    private String a [] = {"0.5","1","2","3","4","5","6","7","8","9","10"};
    private String b [] = {"0.5","1","2","3","4","5","6","7","8","9","10"};
    private String c [] = {"0.5","1","2","3","4","5","6","7","8","9","10"};
    private String d [] = {"0.5","1","2","3","4","5","6","7","8","9","10"};
    private String e [] = {"0.5","1","2","3","4","5","6","7","8","9","10"};
    private String g [] = {"0.5","1","2","3","4","5","6","7","8","9","10"};
    private String h [] = {"0.5","1","2","3","4","5","6","7","8","9","10"};

    private String i [] = {"0.5","1","2","3","4","5","6","7","8","9","10"};

    public Food(String textField1)
    {
        f=new JFrame();
        cL=new JLabel("price :  29 tk/kg");
        csdL=new JLabel("price : 35 tk/kg");
        ckL=new JLabel("price : 35 tk/kg");
        biscL=new JLabel("price : 25 tk/kg");
        nodL=new JLabel("price :  35 tk/kg");
        chocL=new JLabel("price : 25 tk/kg");
        cofL=new JLabel("price :  95tk/kg");
        soupL=new JLabel("price : 49 tk/kg");



/*
        cB=new JButton(" Brinjal");
        csdB=new JButton(" Carrot");
        ckB=new JButton("Cucumber");
        biscB=new JButton("Potato");
        nodB=new JButton("Onion");
        chocB=new JButton("Tomato ");
        cofB=new JButton(" Sweet Potato");
        soupB=new JButton("Garlic");

 */
        payB=new JButton("Confirm Order");

        z = new JComboBox<String>(a);
        y = new JComboBox<String>(b);
        x = new JComboBox<String>(c);
        p = new JComboBox<String>(d);
        q = new JComboBox<String>(e);
        r = new JComboBox<String>(g);
        s = new JComboBox<String>(h);
        t = new JComboBox<String>(i);

        cC=new JCheckBox("Brinjal");
        csdC=new JCheckBox("Carrot");
        ckC=new JCheckBox("Cucumber");
        biscC=new JCheckBox("Potato");
        nodC=new JCheckBox("Onion");
        chocC=new JCheckBox("Tomato");
        cofC=new JCheckBox("Sweet Potato");
        soupC=new JCheckBox("Garlic");


        cP=new JButton();
        csdP=new JButton();
        ckP=new JButton();
        biscP=new JButton();
        nodP=new JButton();
        chocP=new JButton();
        cofP=new JButton();
        soupP=new JButton();



        cP.setIcon(new ImageIcon("image/brinjal.png"));
        csdP.setIcon(new ImageIcon("image/carrot.png"));
        ckP.setIcon(new ImageIcon("image/cucumber.png"));
        biscP.setIcon(new ImageIcon("image/potato.png"));
        nodP.setIcon(new ImageIcon("image/onion.png"));
        chocP.setIcon(new ImageIcon("image/tomato.png"));
        cofP.setIcon(new ImageIcon("image/sweetpotato.png"));
        soupP.setIcon(new ImageIcon("image/garlic.png"));

        cP.setBounds(50,100,150,150);
        csdP.setBounds(300,100,150,150);
        ckP.setBounds(550,100,150,150);
        biscP.setBounds(800,100,150,150);
        nodP.setBounds(50,450,150,150);
        chocP.setBounds(300,450,150,150);
        cofP.setBounds(550,450,150,150);
        soupP.setBounds(800,450,150,150);


        z.setBounds(150, 270, 50, 17);
        y.setBounds(400, 270, 50, 17);
        x.setBounds(650, 270, 50, 17);
        p.setBounds(900, 270, 50, 17);
        q.setBounds(150, 618, 50, 17);
        r.setBounds(400, 618, 50, 17);
        s.setBounds(650, 618, 50, 17);
        t.setBounds(900, 618, 50, 17);
        /*
        cB.setBounds(75,300,100,25);
        csdB.setBounds(318,300,100,25);
        ckB.setBounds(580,300,100,25);
        biscB.setBounds(830,300,100,25);
        nodB.setBounds(75,650,100,25);
        chocB.setBounds(318,650,100,25);
        cofB.setBounds(570,650,115,25);
        soupB.setBounds(830,650,100,25);
*/
        cL.setBounds(59,370,100,30);
        csdL.setBounds(318,325,100,30);
        ckL.setBounds(568,325,100,30);
        biscL.setBounds(845,325,100,30);
        nodL.setBounds(59,675,100,30);
        chocL.setBounds(318,675,100,30);
        cofL.setBounds(568,675,100,30);
        soupL.setBounds(838,675,100,30);

        cC.setBounds(50,261,100,30);
        csdC.setBounds(300,261,150,30);
        ckC.setBounds(550,261,100,30);
        biscC.setBounds(800,261,100,30);
        nodC.setBounds(50,611,100,30);
        chocC.setBounds(300,611,100,30);
        cofC.setBounds(550,611,100,30);
        soupC.setBounds(800,611,100,30);
        payB.setBounds(1000,30,150,30);

        f.setSize(1200,800);
        f.setVisible(true);
        f.setLayout(null);

        f.add(cL);
        f.add(csdL);
        f.add(ckL);
        f.add(biscL);
        f.add(nodL);
        f.add(chocL);
        f.add(cofL);
        f.add(soupL);
/*
        f.add(cB);
        f.add(csdB);
        f.add(ckB);
        f.add(biscB);
        f.add(nodB);
        f.add(chocB);
        f.add(cofB);
        f.add(soupB);
*/
        f.add(cP);
        f.add(csdP);
        f.add(ckP);
        f.add(biscP);
        f.add(nodP);
        f.add(chocP);
        f.add(cofP);
        f.add(soupP);

        f.add(z);
        f.add(y);
        f.add(x);
        f.add(p);
        f.add(q);
        f.add(r);
        f.add(s);
        f.add(t);


        f.add(cC);
        f.add(csdC);
        f.add(ckC);
        f.add(biscC);
        f.add(nodC);
        f.add(chocC);
        f.add(cofC);
        f.add(soupC);
        f.add(payB);
        f.getContentPane().setBackground(new Color(252,248,232));

        payB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                double totalAmount=0;
                double cAmount = 0;
                double csdAmount = 0;
                double ckAmount = 0;
                double biscAmount = 0;
                double nodAmount = 0;
                double chocAmount = 0;
                double cofAmount = 0;
                double soupAmount = 0;


                int a = 0;
                int b = 0;
                int c = 0;
                int d = 0;
                int f1 = 0;
                int g = 0;
                int h = 0;
                int i = 0;

                if (cC.isSelected()==true)
                {
                    a = (z.getSelectedIndex())+1;
                    cAmount = a*29;
                }
                if (csdC.isSelected()==true)
                {
                    b = y.getSelectedIndex()+1;
                    csdAmount= b*35;
                }
                if (ckC.isSelected()==true)
                {
                    c = x.getSelectedIndex()+1;
                    ckAmount= c*35;
                }
                if(biscC.isSelected()==true)
                {   d=p.getSelectedIndex()+1;
                    biscAmount=d*25;

                } if(nodC.isSelected()==true)
                {   f1=q.getSelectedIndex()+1;
                    nodAmount=f1*35;

                } if(chocC.isSelected()==true)
                {   g=r.getSelectedIndex()+1;
                    chocAmount=g*25;

                } if(cofC.isSelected()==true)
                {   h=s.getSelectedIndex()+1;
                    cofAmount=h*95;

                } if(soupC.isSelected()==true)
                {   i=t.getSelectedIndex()+1;
                    soupAmount=i*49;

                }
                totalAmount =cAmount+csdAmount+ ckAmount+biscAmount+ nodAmount+chocAmount+cofAmount+soupAmount;

                if (totalAmount!=0)
                {
                    int x = JOptionPane.showConfirmDialog(null, "Your Bill = "+totalAmount+" tk. Confirm Order?"," Conformation of Order", 0);
                    if (x==0)
                    {
                         new Payment(totalAmount, textField1);
                        f.setVisible(false);


                        try
                        {
                            File newfile = new File("Data/Latest_Order.txt");
                            newfile.createNewFile();
                            FileWriter file = new FileWriter("Data/Latest_Order.txt");

                            file.write("User Name : "+textField1+"\nBrinjal--- "+a+" piece---"+cAmount+" tk."
                                    +"\nCarrot---"+b+" piece---"+csdAmount+" tk."
                                    +"\nCucumber---"+c+" piece---"+ckAmount+" tk."
                                    +"\nPotato---"+d+" piece---"+biscAmount+" tk."
                                    +"\nOnion---"+f+" piece---"+nodAmount+" tk."
                                    +"\nTomato---"+g+" piece---"+chocAmount+" tk."
                                    +"\nSweet Potato---"+h+" piece---"+cofAmount+" tk."
                                    +"\nGarlic---"+i+" piece---"+soupAmount+" tk."
                                    +"\nTotal= "+totalAmount+" tk.");
                            file.close();

                        }
                        catch(IOException io)
                        {
                            JOptionPane.showMessageDialog(null, "An error Occured and failed to create the file");
                            io.printStackTrace();
                        }

                    }
                }
                else
                {
                    JOptionPane.showMessageDialog(null, "Please select something before placing order!", "Message", 0);
                }

            }
        });




    }

}
