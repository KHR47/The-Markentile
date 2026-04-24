
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.nio.file.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Health_Beauty {
    JFrame f;
    JLabel label1, label2, label3, label4, ll3;
    JLabel trmL, qntL, faceL, qntL2, lotnL, qntL3,shampL,qntL4,perfL,qntl5,hoilL,qntL6,tbrushL,qntL7,npolishL,qntL8, l7, l8, bl4;
    JButton trmP, payB, faceP, lotnP, shampP,perfP,hoilP,tbrushP,npolishP,p5, p6, p7, p8;
    JButton trmB, faceB, lotnB,shampB,perfB,hoilB,tbrushB,npolishB, b4, b5, b6, b7, b8, b9, b10, b11;
    private JCheckBox trmC, faceC, lotnC, shampC,perfC,hoilC,tbrushC,npolishC;


    ImageIcon i1;
    private JComboBox<String> z;
    private JComboBox<String> y;
    private JComboBox<String> x;
    private JComboBox<String> p;
    private JComboBox<String> q;
    private JComboBox<String> r;
    private JComboBox<String> s;
    private JComboBox<String> t;
    private String a [] = {"1","2","3","4","5","6","7","8","9","10"};
    private String b [] = {"1","2","3","4","5","6","7","8","9","10"};
    private String c [] = {"1","2","3","4","5","6","7","8","9","10"};
    private String d [] = {"1","2","3","4","5","6","7","8","9","10"};
    private String e [] = {"1","2","3","4","5","6","7","8","9","10"};
    private String g [] = {"1","2","3","4","5","6","7","8","9","10"};
    private String h [] = {"1","2","3","4","5","6","7","8","9","10"};
    private String i [] = {"1","2","3","4","5","6","7","8","9","10"};
    public Health_Beauty()
    {
        f=new JFrame();
        trmL=new JLabel("price : 280 tk/pcs");
        faceL=new JLabel("price : 350 tk/pcs");
        lotnL=new JLabel("price : 250 tk/pcs");
        shampL=new JLabel("price : 280 tk/pcs");
        perfL=new JLabel("price : 480 tk/pcs");
        hoilL=new JLabel("price : 240 tk/pcs");
        tbrushL=new JLabel("price : 80 tk/pcs");
        npolishL=new JLabel("price : 300 tk/pcs");

        trmB=new JButton("Shave Foam");
        faceB=new JButton("Face Wash");
        lotnB=new JButton("Lotion");
        shampB=new JButton("Shampoo");
        perfB=new JButton("Perfume");
        hoilB=new JButton(" Hair Oil");
        tbrushB=new JButton("Tooth Brush");
        npolishB=new JButton("Nail Polish");
        payB=new JButton("Confirm Order");

        z = new JComboBox<String>(a);
        y = new JComboBox<String>(b);
        x = new JComboBox<String>(c);
        p = new JComboBox<String>(d);
        q = new JComboBox<String>(e);
        r = new JComboBox<String>(g);
        s = new JComboBox<String>(h);
        t = new JComboBox<String>(i);

        trmC=new JCheckBox("Shave Foam");
        faceC=new JCheckBox("Face Wash");
        lotnC=new JCheckBox("Lotion");
        shampC=new JCheckBox("Shampoo");
        perfC=new JCheckBox("Perfume");
        hoilC=new JCheckBox("Hair Oil");
        tbrushC=new JCheckBox("Tooth Brush");
        npolishC=new JCheckBox("Nail Polish");

        trmP=new JButton();
        faceP=new JButton();
        lotnP=new JButton();
        shampP=new JButton();
        perfP=new JButton();
        hoilP=new JButton();
        tbrushP=new JButton();
        npolishP=new JButton();


        trmP.setIcon(new ImageIcon("image/foam.png"));
        faceP.setIcon(new ImageIcon("image/cleanser.png"));
        lotnP.setIcon(new ImageIcon("image/lotion.png"));
        shampP.setIcon(new ImageIcon("image/shampoo.png"));
        perfP.setIcon(new ImageIcon("image/perfume.png"));
        hoilP.setIcon(new ImageIcon("image/oil.png"));
        tbrushP.setIcon(new ImageIcon("image/brush.png"));
        npolishP.setIcon(new ImageIcon("image/npolish.png"));
        payB.setIcon(new ImageIcon("image/Trimmer.jpg"));

        trmP.setBounds(50,100,150,150);
        faceP.setBounds(300,100,150,150);
        lotnP.setBounds(550,100,150,150);
        shampP.setBounds(800,100,150,150);
        perfP.setBounds(50,450,150,150);
        hoilP.setBounds(300,450,150,150);
        tbrushP.setBounds(550,450,150,150);
        npolishP.setBounds(800,450,150,150);

        z.setBounds(150, 270, 50, 17);
        y.setBounds(400, 270, 50, 17);
        x.setBounds(650, 270, 50, 17);
        p.setBounds(900, 270, 50, 17);
        q.setBounds(150, 618, 50, 17);
        r.setBounds(400, 618, 50, 17);
        s.setBounds(650, 618, 50, 17);
        t.setBounds(900, 618, 50, 17);

        trmB.setBounds(75,300,110,25);
        faceB.setBounds(325,300,100,25);
        lotnB.setBounds(580,300,100,25);
        shampB.setBounds(830,300,100,25);
        perfB.setBounds(75,650,100,25);
        hoilB.setBounds(300,650,100,25);
        tbrushB.setBounds(560,650,130,25);
        npolishB.setBounds(830,650,100,25);

        trmL.setBounds(52,350,100,30);
        faceL.setBounds(300,350,100,30);
        lotnL.setBounds(550,350,100,30);
        shampL.setBounds(850,350,100,30);
        perfL.setBounds(52,700,100,30);
        hoilL.setBounds(300,700,100,30);
        tbrushL.setBounds(550,700,100,30);
        npolishL.setBounds(850,700,100,30);

        trmC.setBounds(50,261,100,30);
        faceC.setBounds(300,261,100,30);
        lotnC.setBounds(550,261,100,30);
        shampC.setBounds(800,261,100,30);
        perfC.setBounds(50,611,100,30);
        hoilC.setBounds(300,611,100,30);
        tbrushC.setBounds(550,611,100,30);
        npolishC.setBounds(800,611,100,30);
        payB.setBounds(1000,30,150,30);

        f.setSize(1200,800);
        f.setLayout(null);
        f.setVisible(true);
        f.add(trmL);
        f.add(faceL);
        f.add(lotnL);
        f.add(shampL);
        f.add(perfL);
        f.add(hoilL);
        f.add(tbrushL);
        f.add(npolishL);

        f.add(trmB);
        f.add(faceB);
        f.add(lotnB);
        f.add(shampB);
        f.add(perfB);
        f.add(hoilB);
        f.add(tbrushB);
        f.add(npolishB);


        f.add(trmP);
        f.add(faceP);
        f.add(lotnP);
        f.add(shampP);
        f.add(perfP);
        f.add(hoilP);
        f.add(tbrushP);
        f.add(npolishP);

        f.add(z);
        f.add(y);
        f.add(x);
        f.add(p);
        f.add(q);
        f.add(r);
        f.add(s);
        f.add(t);

        f.add(trmC);
        f.add(faceC);
        f.add(lotnC);
        f.add(shampC);
        f.add(perfC);
        f.add(hoilC);
        f.add(tbrushC);
        f.add(npolishC);
        f.add(payB);
        f.getContentPane().setBackground(new Color(252,248,232));
        payB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                double totalAmount=0;
                double trmAmount = 0;
                double faceAmount = 0;
                double lotnAmount = 0;
                double shampAmount = 0;
                double perfAmount = 0;
                double hoilAmount = 0;
                double tbrushAmount = 0;
                double npolishAmount = 0;


                int a = 0;
                int b = 0;
                int c = 0;
                int d = 0;
                int f = 0;
                int g = 0;
                int h = 0;
                int i = 0;
                if (trmC.isSelected()==true)
                {
                    a = (z.getSelectedIndex())+1;
                    trmAmount = a*280;
                }
                if (faceC.isSelected()==true)
                {
                    b = y.getSelectedIndex()+1;
                    faceAmount= b*350;
                }
                if (lotnC.isSelected()==true)
                {
                    c = x.getSelectedIndex()+1;
                    lotnAmount= c*250;
                }
                if(shampC.isSelected()==true)
                {   d=p.getSelectedIndex()+1;
                    shampAmount=d*280;

                } if(perfC.isSelected()==true)
                {   f=q.getSelectedIndex()+1;
                    perfAmount=f*480;

                } if(hoilC.isSelected()==true)
                {   g=r.getSelectedIndex()+1;
                    hoilAmount=g*240;

                } if(tbrushC.isSelected()==true)
                {   h=s.getSelectedIndex()+1;
                    tbrushAmount=h*80;

                } if(npolishC.isSelected()==true)
                {   i=t.getSelectedIndex()+1;
                    npolishAmount=i*300;

                }
                totalAmount =trmAmount+faceAmount+ lotnAmount+shampAmount+ perfAmount+hoilAmount+tbrushAmount+  npolishAmount;

                if (totalAmount!=0)
                {
                    int x = JOptionPane.showConfirmDialog(null, "Your Bill = "+totalAmount+" tk. Confirm Order?"," Conformation of Order", 0);
                    if (x==0)
                    {
                        // new Payment(totalAmount, "Egg", f);
                        // frame.setVisible(false);


                        try
                        {
                            File newfile = new File("Data/Latest_Order.txt");
                            newfile.createNewFile();
                            FileWriter file = new FileWriter("Data/Latest_Order.txt");

                            file.write("Trimmer--- "+a+" piece---"+trmAmount+" tk."
                           +"\nFace_Wash--- "+b+" piece---"+faceAmount+" tk."
                                    +"\nLotion---"+c+" piece---"+lotnAmount+" tk."
                                    +"\nShampoo---"+d+" piece---"+shampAmount+" tk."
                                    +"\nPerfume---"+f+" piece---"+perfAmount+" tk."
                                    +"\nHair_Oil---"+g+" piece---"+hoilAmount+" tk."
                                    +"\nTooth_Brush---"+h+" piece---"+tbrushAmount+" tk."
                                    +"\nNail_Polish---"+i+" piece---"+npolishAmount+" tk."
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

