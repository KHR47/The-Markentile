import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.*;
import java.awt.event.*;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.io.*;
import java.nio.file.*;

public class ForgotPassword2 {
    private JFrame frame;
    private JLabel newPassLabel,forgetLabel;
    private JLabel confPassLabel;
    private JPasswordField newPass;
    private JPasswordField confPass;
    private JButton next2;
    int totalLines;

    public ForgotPassword2()
    {
        frame = new JFrame();
        frame.setSize(850, 550);
        frame.setTitle("Reset Password");
        frame.setResizable(false);
        frame.setLayout(null);

        forgetLabel = new JLabel("Reset Password");
        forgetLabel.setBounds(365, 20, 200, 50);

        newPassLabel = new JLabel("New Password:");
        newPassLabel.setBounds(385, 230, 180, 50);

        newPass = new JPasswordField();
        newPass.setBounds(575, 242, 180, 30);

        confPassLabel = new JLabel("Confirm Password:");
        confPassLabel.setBounds(385, 266, 190, 50);

        confPass = new JPasswordField();
        confPass.setBounds(575, 278, 180, 30);

        next2 = new JButton("next");
        next2.setBounds(752, 316, 45, 45);

        frame.add(newPassLabel);
        frame.add(forgetLabel);
        frame.add(confPassLabel);
        frame.add(newPass);
        frame.add(confPass);
        frame.add(next2);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        next2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try
                {
                    File userfile = new File("Data/user.txt");
                    if (userfile.exists())
                    {
                        BufferedReader readFile = new BufferedReader(new FileReader("Data/user.txt"));

                        while (readFile.readLine() != null)
                        {
                            totalLines++;
                        }
                        readFile.close();
                    }

                    String newpass1 = newPass.getText();
                    String newpass2 = "Password : " + newPass.getText();
                    boolean newpass3 = newpass1.isEmpty();

                    String confpass1 = confPass.getText();
                    String confpass2 = "Password : " + confPass.getText();
                    boolean confpass3 = confpass1.isEmpty();
                    boolean check = newpass1.equals(confpass1);

                    if (newpass3 == true || confpass3 == true)
                    {
                        showMessageDialog(null, "Enter password", "Error",
                                JOptionPane.WARNING_MESSAGE);
                    }

                    else if (check == false)
                    {
                        showMessageDialog(null, "Password not matching", "Error",
                                JOptionPane.WARNING_MESSAGE);
                    }

                    else
                    {
                        String tempfile = "Data/temp.txt";
                        File oldFile = new File("Data/user.txt");
                        File newFile = new File("Data/temp.txt");
                        int l = 0;
                        // deleteLine = ForgetPass1.i + 2;
                        String currentline;

                        FileWriter fileWriter = new FileWriter(tempfile, true);
                        BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                        PrintWriter printWriter = new PrintWriter(bufferedWriter);

                        FileReader fr = new FileReader("Data/user.txt");
                        BufferedReader br = new BufferedReader(fr);

                        int n = (ForgotPassword.deleteLine) + 2;
                        while ((currentline = br.readLine()) != null)
                        {
                            l++;
                            if (n != l)
                            {
                                printWriter.println(currentline);
                            }
                            else
                            {
                                printWriter.println(confpass2);
                            }
                        }
                        printWriter.flush();
                        printWriter.close();
                        fr.close();
                        br.close();
                        bufferedWriter.close();
                        fileWriter.close();

                        oldFile.delete();
                        File dumb = new File("Data/user.txt");
                        newFile.renameTo(dumb);
                        new Login();
                        frame.setVisible(false);

                    }
                }

                catch (Exception ex)
                {
                    System.out.println(ex);

                }



            }
        });

    }
}
