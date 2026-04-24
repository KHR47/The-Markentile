
import java.io.*;
import java.lang.*;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.*;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
public class PaymentSuccess {
    private JFrame frame;
    private JLabel label1;
    private JLabel label2;
    JTextArea display;

    public PaymentSuccess( String textField1) {
        frame = new JFrame();
        frame.setTitle("Payment Success");
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        frame.setVisible(true);

        ImageIcon successIcon = new ImageIcon("icons/success.png");
        Image scaledImage = successIcon.getImage().getScaledInstance(120, 120, Image.SCALE_DEFAULT);
        successIcon = new ImageIcon(scaledImage);

        label1 = new JLabel("Transaction Completed Successfully!!!");
        label1.setIcon(successIcon);
        label1.setVerticalTextPosition(JLabel.BOTTOM);
        label1.setHorizontalTextPosition(JLabel.CENTER);
        label1.setForeground(Color.BLACK);
        label1.setFont(new Font("Segoe UI Black", Font.PLAIN, 28));
        label1.setBounds(135, 0, 570, 200);

        frame.add(label1);

        display = new JTextArea (5, 5);
        display.setBounds(65,170,450,250);
        frame.add(display);

        String line1=" ";
        String line2=" ";
        String line3=" ";
        String line4=" ";
        String line5=" ";
        String line6=" ";
        String line7=" ";
        String line8=" ";
        String line9=" ";

        try
        {
            String userNameS = "User Name : " + textField1;
            BufferedReader reader = new BufferedReader(new FileReader("Data/Latest_Order.txt"));

            int totalLines = 0;
            while (reader.readLine() != null)
            {
                totalLines++;
            }
            reader.close();

            for (int i = 0; i <=totalLines; i++)
            {
                line1 = Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get(i);

                if (line1.equals(userNameS))
                {
                    line2 = Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get((i + 2));
                    line3 = Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get((i + 3));
                    line4 = Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get((i + 4));
                    line5 = Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get((i + 5));
                    line6 = Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get((i + 6));
                    line7 = Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get((i + 7));
                    line8= Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get((i + 8));
                    line9= Files.readAllLines(Paths.get("Data/Latest_Order.txt")).get((i + 9));
                    break;
                }
            }

        }
        catch (Exception ex)
        {
            //  new Home(f);
            System.out.println(ex);
           // JOptionPane.showMessageDialog(null, "Something went horribly wrong", "Warning!", 0);

        }
        display.setText(" Order Details:"+"\n\n "+line1+"\n "+line2+"\n   "+line3+"\n   "+line4+"\n   "+line5+"\n   "+line6+"\n   "+line7+"\n   "+line8+"\n   "+line9);
        display.setEditable(false);

    }
}
