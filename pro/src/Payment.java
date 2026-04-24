import java.lang.*;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.InputMismatchException;
import javax.swing.*;
import javax.swing.border.EtchedBorder;
public class Payment {
    private JFrame frame;
    private JLabel title;
    private JLabel title1;
    private JLabel message;
    private JLabel cardHolderName;
    private JLabel cardNumber;
    private JLabel validOn;
    private JLabel cvc_cvv;

    private JTextField tfUName;
    private JTextField tfcn;
    private JTextField tfvo;
    private JPasswordField pfcvc_cvv;

    private JButton confirmButton;
    private JButton exitButton;
    private JButton previous;


    private double z;
    private String f;

    public Payment(double amount, String textField1) {


        frame = new JFrame("Payment Information");

        title = new JLabel("Complete Your Payment");
        title.setBounds(420, 20, 500, 50);
        frame.add(title);


        title1 = new JLabel("We Accept Only");
        title1.setBounds(420, 80, 500, 50);
        frame.add(title1);





        message = new JLabel("Please Fillup Your Card Details Below:");
        message.setBounds(420, 130, 400, 50);
        frame.add(message);


        cardHolderName = new JLabel("Card Holder Name: ");
        cardHolderName.setBounds(420, 170, 180, 50);
        frame.add(cardHolderName);


        cardNumber = new JLabel("Enter Card Number: ");
        cardNumber.setBounds(420, 210, 500, 50);
        frame.add(cardNumber);


        validOn = new JLabel("Valid On: ");
        validOn.setBounds(420, 250, 500, 50);
        frame.add(validOn);

        cvc_cvv = new JLabel("CVC/CVV: ");

        cvc_cvv.setBounds(640, 250, 500, 50);
        frame.add(cvc_cvv);


        tfUName = new JTextField();
        tfUName.setBounds(600, 185, 240, 23);
        tfUName.setVisible(true);
        frame.add(tfUName);


        tfcn = new JTextField();
        tfcn.setBounds(600, 225, 240, 23);
        frame.add(tfcn);


        tfvo = new JTextField();
        tfvo.setBounds(505, 265, 100, 23);
        frame.add(tfvo);


        pfcvc_cvv = new JPasswordField();
        pfcvc_cvv.setBounds(740, 265, 100, 23);
        pfcvc_cvv.setEchoChar('*');
        frame.add(pfcvc_cvv);


        confirmButton = new JButton("Confirm Payment");
        confirmButton.setBounds(575, 350, 150, 30);
        confirmButton.setFocusable(false);


        confirmButton.setVisible(true);
        frame.add(confirmButton);


        exitButton = new JButton("Exit");
        exitButton.setBounds(700, 410, 100, 30);
        exitButton.setFocusable(false);
        frame.add(exitButton);


        previous = new JButton("Back");
        previous.setBounds(500, 410, 100, 30);
        previous.setFocusable(false);
        frame.add(previous);


        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1000, 550);
        frame.getContentPane().setBackground(Color.decode("#F2F2F2"));
        frame.setResizable(false);
        frame.setLayout(null);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

        previous.addActionListener(new ActionListener() {
            public void actionPerformed (ActionEvent e){

                frame.setVisible(false);
                new userDashBoard(textField1);

            }
        });
        exitButton.addActionListener(new ActionListener() {
            public void actionPerformed (ActionEvent e){

                int a = JOptionPane.showConfirmDialog(null, "Do you want to exit?", "Exit Confirmation", 0);
                if (a == 0) {
                    System.exit(0);

                }
            }
        });
        confirmButton.addActionListener(new ActionListener() {
            public void actionPerformed (ActionEvent e){

                String a = tfUName.getText();
                String b = tfcn.getText();
                String c = tfvo.getText();
                String d = pfcvc_cvv.getText();
                if (a.isEmpty() || b.isEmpty() || c.isEmpty() || d.isEmpty()) {
                    JOptionPane.showInternalMessageDialog(null, "Please fill up all the necessary details");
                }
                else {
                    try {
                        long m = Long.parseLong(b);
                        long n = Long.parseLong(c);
                        long o = Long.parseLong(d);

                        if (b.length() != 16) {
                            JOptionPane.showMessageDialog(null, "Card number should't have more than 16 digit ", "Alert!", 0);
                        } else if (c.length() != 4) {
                            JOptionPane.showMessageDialog(null, "Valid On must be MMYY ", "Alert!", 0);
                        } else if (d.length() != 3) {
                            JOptionPane.showMessageDialog(null, "CVV code number should have 3 digit ", "Alert!", 0);
                        } else if (b.length() == 16 && d.length() == 3) {
                            new PaymentSuccess(textField1);
                            frame.setVisible(false);
                        }
                        try {
                            File newfile = new File("Data/Latest Payment details.txt");
                            newfile.createNewFile();
                            FileWriter writeFile = new FileWriter("Data/Latest Payment details.txt");

                            writeFile.write("Card Holder Name : " + a + "\nCard Number :" + b +
                                    "\nValid On : " + c + "\nCVC/CVV Code : " + d);
                            writeFile.close();

                        } catch (IOException io) {
                            JOptionPane.showMessageDialog(null, "An error Occured while writting file");
                            io.printStackTrace();
                        }
                    }catch(InputMismatchException a1)
                    {
                        JOptionPane.showMessageDialog(null, "Please enter valid card no or code!", "Alert!", 0);
                    }
                    catch(NumberFormatException a2)
                    {
                        JOptionPane.showMessageDialog(null, "Please enter valid information!", "Alert!", 0);
                    }

                }
            }

        });
    }
}










