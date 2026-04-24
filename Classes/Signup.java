package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import static javax.swing.JOptionPane.showMessageDialog;

public class Signup extends SignupC{
    JFrame frame1;
    JPanel leftPanel, panel;
    JLabel  fnamL,phnL,addL,emailL, unamL, passL,rePassL,cpL,cap2L;
    JTextField  fnamT,phnT,addT,emailT, unamT, passT,rePassT,cpT;
    JButton sbmitB, lginB;
    ImageIcon icon;
    Font font;



    Signup() {

        font = new Font("System", Font.TYPE1_FONT, 16);

        frame1 = new JFrame();
        frame1.setTitle("Sign Up");
        frame1.setSize(1366, 768);
        frame1.setLocationRelativeTo(null);
        frame1.setLayout(null);
        frame1.setResizable(false);
        frame1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame1.setVisible(true);

        icon = new ImageIcon("image/logo1.png");
        frame1.setIconImage(icon.getImage());
        frame1.getContentPane().setBackground(Color.decode("#C1D0B5"));

        leftPanel = new JPanel();
        leftPanel.setBounds(0, 0, 680, 760);
        frame1.add(leftPanel);

        ImageIcon imagebg = new ImageIcon("image/logo1.png");
        JLabel background = new JLabel(imagebg);
        background.setBounds(0, 0, 300, 430);
        leftPanel.add(background);

        fnamL = new JLabel("Full Name");
        fnamL.setBounds(700, 90, 200, 40);
        fnamL.setForeground(Color.decode("#0C134F"));
        fnamL.setFont(font);
        frame1.add(fnamL);


        fnamT = new JTextField();
        fnamT.setBounds(800, 90, 300, 40);
        fnamT.setForeground(Color.decode("#0C134F"));
        fnamT.setFont(font);
        frame1.add(fnamT);

        phnL = new JLabel("Phone NO");
        phnL.setBounds(700, 160, 200, 40);
        phnL.setForeground(Color.decode("#0C134F"));
        phnL.setFont(font);
        frame1.add(phnL);

        phnT = new JTextField();
        phnT.setBounds(800, 160, 200, 40);
        phnT.setForeground(Color.decode("#0C134F"));
        phnT.setFont(font);
        frame1.add(phnT);

        addL = new JLabel("Address");
        addL.setBounds(700, 230, 200, 40);
        addL.setForeground(Color.decode("#0C134F"));
        addL.setFont(font);
        frame1.add(addL);

        addT = new JTextField();
        addT.setBounds(800, 230, 200, 40);
        addT.setForeground(Color.decode("#0C134F"));
        addT.setFont(font);
        frame1.add(addT);

        emailL = new JLabel("Email");
        emailL.setBounds(700, 300, 200, 40);
        emailL.setForeground(Color.decode("#0C134F"));
        emailL.setFont(font);
        frame1.add(emailL);

        emailT = new JTextField();
        emailT.setBounds(800, 300, 300, 40);
        emailT.setForeground(Color.decode("#0C134F"));
        emailT.setFont(font);
        frame1.add(emailT);



        unamL = new JLabel("User Name");
        unamL.setBounds(700, 370, 200, 40);
        unamL.setForeground(Color.decode("#0C134F"));
        unamL.setFont(font);
        frame1.add(unamL);

        unamT = new JTextField();
        unamT.setBounds(800, 370, 200, 40);
        unamT.setForeground(Color.decode("#0C134F"));
        unamT.setFont(font);
        frame1.add(unamT);


        passL = new JLabel("Password");
        passL.setBounds(700, 440, 150, 40);
        passL.setForeground(Color.decode("#0C134F"));
        passL.setFont(font);
        frame1.add(passL);

        passT = new JTextField();
        passT.setBounds(800, 440, 200, 40);
        passT.setForeground(Color.decode("#0C134F"));
        passT.setFont(font);
        frame1.add(passT);


        rePassL= new JLabel("Re-type Password");
        rePassL.setBounds(1050, 400, 150, 40);
        rePassL.setForeground(Color.decode("#0C134F"));
        rePassL.setFont(font);
        frame1.add(rePassL);

        rePassT = new JTextField();
        rePassT.setBounds(1050, 440, 150, 40);
        rePassT.setForeground(Color.decode("#0C134F"));
        rePassT.setFont(font);
        frame1.add(rePassT);


        cpL=new JLabel("Captcha");
        cpL.setBounds(700, 500, 200, 40);
        cpL.setForeground(Color.decode("#0C134F"));
        cpL.setFont(font);
        frame1.add(cpL);

        cpT=new JTextField();
        cpT.setBounds(800, 500, 100, 40);
        cpT.setForeground(Color.decode("#0C134F"));
        cpT.setFont(font);
        frame1.add(cpT);




        sbmitB = new JButton("Submit");
        sbmitB.setBounds(832, 577, 400, 40);
        sbmitB.setBackground(Color.orange);
        sbmitB.setFont(new Font("System", Font.BOLD, 18));
        sbmitB.setFocusable(false);
        frame1.add(sbmitB);


        lginB = new JButton("Login");
        lginB.setBounds(1100, 650, 105, 30);
        lginB.setBackground(Color.YELLOW);
        lginB.setFont(new Font("System", Font.BOLD, 16));
        lginB.setFocusable(false);
        frame1.add(lginB);

        Random rand = new Random();
        int a = rand.nextInt(10);
        int b = rand.nextInt(10);

        cap2L=new JLabel();
        cap2L.setText(" "+a+"+"+b+" ");
        cap2L.setBounds(760, 500, 100, 40);

        cap2L.setForeground(Color.decode("#0C134F"));
        cap2L.setFont(font);
        frame1.add(cap2L);





        sbmitB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name=fnamT.getText();
                String addr=addT.getText();
                String phone=phnT.getText();
                String captcha=cpT.getText();
                String gmail = emailT.getText(); 
                String unam = unamT.getText().toLowerCase(); 
                String pass = passT.getText();
                String rePass= rePassT.getText();
                int result = 0;

                if (name.isEmpty()||addr.isEmpty()||phone.isEmpty()||captcha.isEmpty()||gmail.isEmpty()
                        || unam.isEmpty() || pass.isEmpty()|| rePass.isEmpty()) {
                    showMessageDialog(null, "Please fill all of the fields.", "Warning!",
                            JOptionPane.WARNING_MESSAGE);

                } else {
                    int capInt=0;
                    try{
                        capInt=Integer.parseInt(captcha);
                    }catch (Exception ex){
                        showMessageDialog(null, "Whrong captcha input ", "null", 2);
                    }
                    if(capInt !=(a+b))
                    {
                        JOptionPane.showMessageDialog(null, "Wrong Captcha.", "Warning!", JOptionPane.WARNING_MESSAGE);
                    }
                    else if(!pass.equals(rePass))
                    {
                        showMessageDialog(null, "Password & Re-type Password must be same", "null", 2);
                    }
                    else
                    {
                        registration(unam, pass, gmail,phone,addr);
                        frame1.setVisible(false);
                    }

                }


            }

        });





        lginB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == lginB) {
                    new Login();
                    frame1.setVisible(false);
                }
            }
        });

    }

}
