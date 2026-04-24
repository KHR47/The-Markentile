package Classes;

import java.io.*;
import static javax.swing.JOptionPane.showMessageDialog;
public class SignupC {

    int s = 0;
    SignupC(){}
    public void registration(String username, String password, String gmail,String phone,String address) {
        try {

            File file = new File("Data/user.txt");
            if (!file.exists()) {
                file.createNewFile();
            }
            FileWriter fw = new FileWriter(file, true);
            BufferedWriter bw = new BufferedWriter(fw);
            PrintWriter pw = new PrintWriter(bw);



            pw.println("User Name : " + username);
            pw.println("Password : " + password);
            pw.println("Email : " + gmail);
              pw.println("Phone NO :  " + phone);
              pw.println("Address :  " + address);
            pw.println("-------------------------------------- " );
            pw.close();

            showMessageDialog(null,
                    "Registration Successfully Completed \n         You Can Log In now ",
                    "Registration Complete", 1);
            new Login();
            s = 1;

        } catch (Exception ex) {
            System.out.print(ex);
        }
    }
}
