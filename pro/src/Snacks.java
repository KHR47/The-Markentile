import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Snacks {
    public JFrame f;
    JLabel label1, label2, label3, label4, ll3;
    JLabel cL, qntL, csdL, qntL2, ckL, qntL3,biscL,qntL4,nodL,qntL5,chocL,qntL6,cofL,qntL7,soupL,qntL8, l7, l8, bl4,usL;
    JButton cP, payB, csdP, ckP,biscP,nodP,chocP,cofP,soupP ,p5, p6, p7, p8;
    JButton cB, csdB,ckB,biscB,nodB,chocB,cofB,soupB, b4, b5, b6, b7, b8, b9, b10, b11;
     JCheckBox cC, csdC, ckC,biscC,nodC,chocC,cofC,soupC;

    ImageIcon i1;
     JComboBox<String> z;
     JComboBox<String> y;
     JComboBox<String> x;
     JComboBox<String> p;
     JComboBox<String> q;
     JComboBox<String> r;
     JComboBox<String> s;
     JComboBox<String> t;

     String a [] = {"1","2","3","4","5","6","7","8","9","10"};
     String b [] = {"1","2","3","4","5","6","7","8","9","10"};
     String c [] = {"1","2","3","4","5","6","7","8","9","10"};
     String d [] = {"1","2","3","4","5","6","7","8","9","10"};
     String e [] = {"1","2","3","4","5","6","7","8","9","10"};
     String g [] = {"1","2","3","4","5","6","7","8","9","10"};
     String h [] = {"1","2","3","4","5","6","7","8","9","10"};
     String i [] = {"1","2","3","4","5","6","7","8","9","10"};

    public Snacks (String textField1)
    {
        f=new JFrame("");
        cL=new JLabel("price :  20 tk/pcs");
        csdL=new JLabel("price : 25 tk/pcs");
        ckL=new JLabel("price : 50 tk/pcs");
        biscL=new JLabel("price : 18 tk/pcs");
        nodL=new JLabel("price :  40 tk/pcs");
        chocL=new JLabel("price : 80 tk/pcs");
        cofL=new JLabel("price : 10 tk/pcs");
        soupL=new JLabel("price : 50 tk/pcs");
        usL = new JLabel("User :" + " " + textField1);
        usL.setBounds(900, 50, 120, 25);




        cB=new JButton("Chips");
        csdB=new JButton(" Beverage");
        ckB=new JButton("Cake");
        biscB=new JButton("Biscuit");
        nodB=new JButton("noodles");
        chocB=new JButton("Chocolate");
        cofB=new JButton("Coffee");
        soupB=new JButton("Soup");
        payB=new JButton("Confirm Order");

        z = new JComboBox<String>(a);
        y = new JComboBox<String>(b);
        x = new JComboBox<String>(c);
        p = new JComboBox<String>(d);
        q = new JComboBox<String>(e);
        r = new JComboBox<String>(g);
        s = new JComboBox<String>(h);
        t = new JComboBox<String>(i);

        cC=new JCheckBox("Chips");
        csdC=new JCheckBox(" Beverage");
        ckC=new JCheckBox("Cake");
        biscC=new JCheckBox("Biscuit");
        nodC=new JCheckBox("noodles");
        chocC=new JCheckBox("Chocolate");
        cofC=new JCheckBox("Coffee");
        soupC=new JCheckBox("Soup");


        cP=new JButton();
        csdP=new JButton();
        ckP=new JButton();
        biscP=new JButton();
        nodP=new JButton();
        chocP=new JButton();
        cofP=new JButton();
        soupP=new JButton();

        //pic

        cP.setIcon(new ImageIcon("image/Trimmer.jpg"));
        csdP.setIcon(new ImageIcon("image/Facewash.jpg"));
        ckP.setIcon(new ImageIcon("image/Lotion.jpg"));
        biscP.setIcon(new ImageIcon("image/Trimmer.jpg"));
        nodP.setIcon(new ImageIcon("image/Trimmer.jpg"));
        chocP.setIcon(new ImageIcon("image/Trimmer.jpg"));
        cofP.setIcon(new ImageIcon("image/Trimmer.jpg"));
        soupP.setIcon(new ImageIcon("image/Trimmer.jpg"));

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

        cB.setBounds(75,300,100,25);
        csdB.setBounds(300,300,150,25);
        ckB.setBounds(580,300,100,25);
        biscB.setBounds(830,300,100,25);
        nodB.setBounds(75,650,100,25);
        chocB.setBounds(300,650,100,25);
        cofB.setBounds(580,650,100,25);
        soupB.setBounds(830,650,100,25);

        cL.setBounds(52,350,100,30);
        csdL.setBounds(300,350,100,30);
        ckL.setBounds(550,350,100,30);
        biscL.setBounds(850,350,100,30);
        nodL.setBounds(52,700,100,30);
        chocL.setBounds(300,700,100,30);
        cofL.setBounds(550,700,100,30);
        soupL.setBounds(850,700,100,30);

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

        f.add(cB);
        f.add(csdB);
        f.add(ckB);
        f.add(biscB);
        f.add(nodB);
        f.add(chocB);
        f.add(cofB);
        f.add(soupB);
        f.add(usL);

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
                    cAmount = a*20;
                }
                if (csdC.isSelected()==true)
                {
                    b = y.getSelectedIndex()+1;
                    csdAmount= b*25;
                }
                if (ckC.isSelected()==true)
                {
                    c = x.getSelectedIndex()+1;
                    ckAmount= c*50;
                }
                if(biscC.isSelected()==true)
                {   d=p.getSelectedIndex()+1;
                    biscAmount=d*18;

                } if(nodC.isSelected()==true)
                {   f1=q.getSelectedIndex()+1;
                    nodAmount=f1*40;

                } if(chocC.isSelected()==true)
                {   g=r.getSelectedIndex()+1;
                    chocAmount=g*80;

                } if(cofC.isSelected()==true)
                {   h=s.getSelectedIndex()+1;
                    cofAmount=h*10;

                } if(soupC.isSelected()==true)
                {   i=t.getSelectedIndex()+1;
                    soupAmount=i*50;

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

                            file.write( "User Name : "+textField1+"\nChips--- "+a+" piece---"+cAmount+" tk."
                                    +"\nBeverage---"+b+" piece---"+csdAmount+" tk."
                                    +"\nCake---"+b+" piece---"+ckAmount+" tk."
                                    +"\nBiscuit---"+b+" piece---"+biscAmount+" tk."
                                    +"\nNoodles---"+b+" piece---"+nodAmount+" tk."
                                    +"\nChocolate---"+b+" piece---"+chocAmount+" tk."
                                    +"\nCoffee---"+b+" piece---"+cofAmount+" tk."
                                    +"\nSoup---"+b+" piece---"+soupAmount+" tk."
                                    +"\nTotal= "+totalAmount+" tk.");
                            file.close();

                        }
                        catch(IOException io)
                        {
                            JOptionPane.showMessageDialog(null, "An error Occured and failed to create the file");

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
