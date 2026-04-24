import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import static javax.swing.JOptionPane.showMessageDialog;

public class Login extends LoginC {
    JFrame f1;
    JLabel  unam, pass;
    JTextField unamfld;
    JPasswordField passfld;
    JButton  lginbtn, signinbtn,frgtpssB;
    JRadioButton r1, r2;
    int pc = 0;

    Login() {

        f1 = new JFrame();
        unam = new JLabel("User Name");
        pass = new JLabel("Password");
        unamfld = new JTextField();
        passfld = new JPasswordField();
        lginbtn = new JButton("Login");
        signinbtn = new JButton("Sign Up");
        frgtpssB=new JButton("Forget Password");
        r1 = new JRadioButton("Admin Log In");
        r2 = new JRadioButton("User Log In");

        unam.setBounds(300, 250, 100, 30);
        pass.setBounds(300, 300, 100, 30);
        unamfld.setBounds(400, 250, 100, 30);
        passfld.setBounds(400, 300, 100, 30);
        lginbtn.setBounds(300, 400, 100, 30);
        signinbtn.setBounds(475, 400, 100, 30);
        frgtpssB.setBounds(380, 450, 180, 30);
        r1.setBounds(280, 181, 100, 30);
        r2.setBounds(382, 181, 100, 30);


        f1.add(unam);
        f1.add(pass);
        f1.add(unamfld);
        f1.add(passfld);
        f1.add(lginbtn);
        f1.add(signinbtn);
        f1.add(frgtpssB);
        f1.add(r1);
        f1.add(r2);

        f1.setSize(800, 600);
        f1.setLocationRelativeTo(null);
        f1.setLayout(null);
        f1.setVisible(true);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        signinbtn.addActionListener(new ActionListener() {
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
        frgtpssB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                  new ForgotPassword();
                  f1.setVisible(false);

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

