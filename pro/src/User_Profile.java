
import java.lang.*;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.nio.file.Files;
import java.nio.file.Paths;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
public class User_Profile {
    private JButton previous0;
    private JTextArea display;
    private JFrame frame;

    private String f;

    public User_Profile(String unam)
    {
        f=unam;
        frame = new JFrame("Profile");


        display = new JTextArea (5, 5);
        display.setBounds(65,170,450,150);
        frame.add(display);

        String line1=" ";
        String line2=" ";
        String line3=" ";
        String line4=" ";
        String line5=" ";

        try
        {
            String userNameS = "User Name : " + f;
            BufferedReader reader = new BufferedReader(new FileReader("Data/user.txt"));

            int totalLines = 0;
            while (reader.readLine() != null)
            {
                totalLines++;
            }
            reader.close();

            for (int i = 0; i <= totalLines; i++)
            {
                line1 = Files.readAllLines(Paths.get("Data/user.txt")).get(i);

                if (line1.equals(userNameS))
                {
                    line2 = Files.readAllLines(Paths.get("Data/user.txt")).get((i + 2));
                    line3 = Files.readAllLines(Paths.get("Data/user.txt")).get((i + 3));
                    line4 = Files.readAllLines(Paths.get("Data/user.txt")).get((i + 4));
                    line5 = Files.readAllLines(Paths.get("Data/user.txt")).get((i + 5));
                    break;
                }
            }

        }
        catch (Exception ex)
        {
          //  new Home(f);
            JOptionPane.showMessageDialog(null, "Something went horribly wrong", "Warning!", 0);

        }
        display.setText(" User Details:"+"\n\n "+line1+"\n "+line2+"\n User  "+line3+"\n User  "+line4+"\n User creation "+line5);
        display.setEditable(false);


        previous0 = new JButton ("Close");
        previous0.setBounds(230, 350, 100, 30);
        previous0.setFocusable(false);
        previous0.setBackground(Color.LIGHT_GRAY);
        frame.add(previous0);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600,500);
        frame.getContentPane().setBackground(Color.white);
        frame.setLayout (null);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        previous0.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                frame.setVisible(false);


            }
        });

    }
}

