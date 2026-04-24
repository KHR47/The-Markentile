
import java.lang.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.BorderFactory;
import javax.swing.border.Border;
import java.io.*;
import java.nio.file.*;
public class ForgotPassword {
          JFrame f;
          JTextField usT,gmT;
          JLabel usL,gmL;
          JButton nextB;
    protected static int deleteLine;

          public  ForgotPassword()
          {
              f=new JFrame("Pass");
              usL=new JLabel("User Name");
              gmL=new JLabel("G-mail");
              usT=new JTextField();
              gmT=new JTextField();
              nextB=new JButton("Next");
              usL.setBounds(300,200,100,30);
              usT.setBounds(450,200,100,30);
              gmL.setBounds(300,300,100,30);
              gmT.setBounds(450,300,100,30);
              nextB.setBounds(380,400,100,30);

              f.setSize(600,500);
              f.setVisible(true);
              f.setLayout(null);
              f.setLocationRelativeTo(null);

              f.add(usL);
              f.add(usT);
              f.add(gmL);
              f.add(gmT);
              f.add(nextB);


          nextB.addActionListener(new ActionListener() {
              public void actionPerformed(ActionEvent e) {
                  try{
                      if ((!usT.getText().isEmpty() && !gmT.getText().isEmpty())) {
                          String user = "User Name : " + usT.getText();
                          String email = "Email : " + gmT.getText();

                          int totalLines = 0;

                          BufferedReader reader = new BufferedReader(new FileReader("Data/user.txt"));
                          while (reader.readLine() != null) {
                              totalLines++;
                          }
                          reader.close();

                          for (int i = 0; i <= totalLines; i++) {
                              String line = Files.readAllLines(Paths.get("Data/user.txt")).get(i);
                              if (line.equals(user)) {
                                  deleteLine=i;
                                  String line2 = Files.readAllLines(Paths.get("Data/user.txt"))
                                          .get((i + 2));
                                  if (line2.equals(email)) {

                                      new ForgotPassword2();
                                      f.setVisible(false);
                                      break;

                                  }
                              }
                          }
                      }
                      else {
                          showMessageDialog(null, " Fill the blank fields", "Error", JOptionPane.WARNING_MESSAGE);
                      }
              } catch (Exception ex) {
                  showMessageDialog(null, " User Name or Gmail Not Found !!", "Error", JOptionPane.WARNING_MESSAGE);

                  }
              }
          });
}
}
