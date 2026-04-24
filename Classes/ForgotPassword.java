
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
          JFrame f2;
          JTextField usT,gmT;
          JLabel usL,gmL;
          JButton nextB;
          Font font;
          ImageIcon icon;
          JPanel leftPanel;

    protected static int deleteLine;

          public  ForgotPassword()
          {

              font = new Font("System", Font.BOLD, 17);
              f2 = new JFrame();

              f2.setTitle("Forgot Password");
              f2.setSize(960, 520);
              f2.setLocationRelativeTo(null);
              f2.setLayout(null);
              f2.setResizable(false);
              f2.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
              f2.setVisible(true);

              icon = new ImageIcon("image/logo1.png");
              f2.setIconImage(icon.getImage());
              f2.getContentPane().setBackground(Color.decode("#DBDFAA"));

              leftPanel = new JPanel();
              leftPanel.setBounds(0, 0, 480, 600);
              f2.add(leftPanel);

              ImageIcon imagebg = new ImageIcon("image/Forgotpass1.png");
              JLabel background = new JLabel(imagebg);
              background.setBounds(0, 0, 300, 430);
              leftPanel.add(background);

              usL=new JLabel("User Name");
              usL.setBounds(502, 150, 247, 32);
              usL.setFont(font);
              f2.add(usL);


              usT=new JTextField();
              usT.setBounds(635, 154, 285, 32);
              usT.setFont(font);
              f2.add(usT);

              gmL=new JLabel("E-mail");
              gmL.setBounds(502, 220, 247, 32);
              gmL.setFont(font);
              f2.add(gmL);

              gmT=new JTextField();
              gmT.setBounds(635, 224, 285, 32);
              gmT.setFont(font);
              f2.add(gmT);


              nextB=new JButton("Next");
              nextB.setBounds(635,300,100,30);
              nextB.setBackground(Color.ORANGE);
              nextB.setFont(new Font("System", Font.BOLD, 18));
              nextB.setFocusable(false);
              f2.add(nextB);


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
                                      f2.setVisible(false);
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
