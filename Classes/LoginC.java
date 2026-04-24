package Classes;

import java.io.*;
import java.nio.file.*;
import static javax.swing.JOptionPane.showMessageDialog;
public class LoginC {
    int s = 0;

    LoginC() {}

    public void matchAdmin(String textField1, String textField2) {
        try {
            String userNameS = "User Name: " + textField1;
            String passwordS = "Password: " + textField2;
            BufferedReader reader = new BufferedReader(new FileReader("Data/admin.txt"));

            int totalLines = 0;
            while (reader.readLine() != null){
                totalLines++;
            }
            reader.close();

            for (int i = 0; i <= totalLines; i++) {
                String line = Files.readAllLines(Paths.get("Data/admin.txt")).get(i);
                if (line.equals(userNameS)) {
                    String line2 = Files.readAllLines(Paths.get("Data/admin.txt"))
                            .get((i + 1));
                    if (line2.equals(passwordS)) {

                       new AdminDashBoard1(textField1);

                        s = 1;
                        break;

                    }
                }
            }
        } catch (Exception ex) {
            showMessageDialog(null, " Wrong User Name or Password ", "Message", -1);
        }
    }

    public void matchUser(String textField1, String textField2) {

        try {
            String userNameS = "User Name : " + textField1;
            String passwordS = "Password : " + textField2;
            BufferedReader reader = new BufferedReader(new FileReader("Data/user.txt"));

            int totalLines = 0;
            while (reader.readLine() != null)
                totalLines++;
            reader.close();

            for (int i = 0; i <= totalLines; i++) {
                String line = Files.readAllLines(Paths.get("Data/user.txt")).get(i);
                if (line.equals(userNameS)) {
                    String line2 = Files.readAllLines(Paths.get("Data/user.txt"))
                            .get((i + 1));
                    if (line2.equals(passwordS)) {


                        new userDashBoard(textField1);
                        s = 2;
                        break;
                    }
                }
            }
        } catch (Exception ex) {
            showMessageDialog(null, " Wrong User Name or Password ", "Message", -1);
        }
    }
}
