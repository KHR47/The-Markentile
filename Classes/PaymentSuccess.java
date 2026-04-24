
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
import java.util.Scanner;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
public class PaymentSuccess {
    JFrame f;
    JLabel l1,l2;

    public PaymentSuccess()
    {
        f=new JFrame("");
        f.setSize(600,400);
        f.setVisible(false);
        f.setLayout(null);

        l1=new JLabel("Transaction Completed Successfully!!!");
        l1.setBounds(50,75,400,300);
        l2=new JLabel("====Bill Details ====");
        l2.setBounds(100,200,200,40);

        f.add(l1);
        f.add(l2);


    }
}
