package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static javax.swing.JOptionPane.showMessageDialog;

public class Login extends LoginC {

    ImageIcon icon;
    JPanel panel, leftPanel;
    JFrame f1;
    JLabel topl, unam, pass,frameImage;
    JTextField unamfld;
    JPasswordField passfld;
    JButton  lginbtn, signupbtn,frgtpssB;
    JRadioButton r1, r2;
    Font font;
    int pc = 0;
    int s = 0;


    //ImageIcon imagebg = new ImageIcon("image/background1.png");

    Login() {

        font = new Font("System", Font.BOLD, 23);
        f1 = new JFrame();

        f1.setTitle("Super Shop System");
        f1.setSize(960, 520);
        f1.setLocationRelativeTo(null);
        f1.setLayout(null);
        f1.setResizable(false);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f1.setVisible(true);

        icon = new ImageIcon("image/logo1.png");
        f1.setIconImage(icon.getImage());
        f1.getContentPane().setBackground(Color.decode("#DBDFAA"));

        leftPanel = new JPanel();
        leftPanel.setBounds(0, 0, 480, 600);
        f1.add(leftPanel);

        ImageIcon imagebg = new ImageIcon("image/background1.png");
        JLabel background = new JLabel(imagebg);
        background.setBounds(0, 0, 300, 430);
        leftPanel.add(background);

        topl = new JLabel("");
        topl.setBounds(500, 50, 480, 50);
        topl.setBackground(Color.BLUE);
        topl.setForeground(Color.BLACK);
        topl.setFont(new Font("Times new roman", Font.BOLD, 30));
        f1.add(topl);

        unam = new JLabel("Username:");
        unam.setBounds(502, 150, 247, 32);
        unam.setForeground(Color.BLACK);
        unam.setFont(font);
        f1.add(unam);

        unamfld = new JTextField();
        unamfld.setBounds(635, 154, 285, 32);
        unamfld.setFont(font);
        f1.add(unamfld);

        pass = new JLabel("Password:");
        pass.setBounds(502, 220, 247, 32);
        pass.setForeground(Color.BLACK);
        pass.setFont(font);
        f1.add(pass);

        passfld = new JPasswordField();
        passfld.setBounds(635, 224, 285, 32);
        passfld.setFont(font);
        f1.add(passfld);

        lginbtn = new JButton("Log In");
        lginbtn.setBounds(635, 294, 120, 35);
        lginbtn.setBackground(Color.ORANGE);
        lginbtn.setFont(new Font("System", Font.BOLD, 18));
        lginbtn.setFocusable(false);
        f1.add(lginbtn);

        signupbtn = new JButton("Sign Up");
        signupbtn.setBounds(805, 294, 120, 35);
        signupbtn.setBackground(Color.ORANGE);
        signupbtn.setFont(new Font("System", Font.BOLD, 18));
        signupbtn.setFocusable(false);
        f1.add(signupbtn);


        r1 = new JRadioButton("Admin Log In");
        r2 = new JRadioButton("User Log In");
        r1.setBounds(600, 60, 100, 30);
        r2.setBounds(770, 60, 100, 30);
        f1.add(r1);
        f1.add(r2);






        signupbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

              //  if (e.getSource() == signinbtn) {
                    new Signup();
                    f1.setVisible(false);

                
            }
        });

        r1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == r1) {
                    pc = 1;
                }
            }
        });

        r2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                if (e.getSource() == r2) {
                    pc = 2;
                }
            }
        });

        lginbtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                String username = unamfld.getText().toLowerCase(); 
                String password = passfld.getText(); 
                if (pc == 1) {
                    if ((!username.isEmpty() && !password.isEmpty())) {

                        matchAdmin(username, password);

                        if (s == 1) {
                            f1.setVisible(false);
                        }

                    } else {
                        showMessageDialog(null, " Fill the blank fields ", "Message", -1);
                    }
                }

                else if (pc == 2) {
                    if (!username.isEmpty() && !password.isEmpty()) {

                        matchUser(username, password);

                        if (s == 2) {
                            f1.setVisible(false);
                        }

                    } else {
                        showMessageDialog(null, " Fill all fields ", "Message", -1);
                    }

                } else  {
                    showMessageDialog(null, " Choose User type ", "Message", -1);
                }

            }
        });
    }


}

