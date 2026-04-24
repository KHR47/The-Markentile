package Classes;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;
import java.nio.file.*;



public class AdminDashBoard1 extends JFrame  
{
	
    JFrame frame;
	JPanel panel;
    JLabel  usinfoL, usL;
    JScrollPane scroll;
    JTable table;
    DefaultTableModel model;
    JButton sgB, dlB,addB;



    private String[] column = { "User Name", "Password", "Email","Phone NO ","Address"};
    private String[] rows = new String[7];

    AdminDashBoard1(String textField1) {

        //frame = new JFrame();
		
		 this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         this.setLayout(null);
         this.setSize(960, 550);
         this.setResizable(false);
         this.setLocationRelativeTo(null);
         this.setVisible(true);
		 
		 panel = new JPanel();
         panel.setLayout(null);
         panel.setBackground(Color.decode("#DBDFAA"));
         panel.setBounds(0, 0, 960, 550);
         panel.setVisible(true);
         this.add(panel);


        usinfoL = new JLabel("All User Information");
        usinfoL.setBounds(410, 70, 600, 40);

        usL = new JLabel("User :" + " " + textField1);
        usL.setBounds(30, 25, 120, 25);
        panel.add(usL);
        panel.add(usinfoL);

        sgB = new JButton("Sign Out");
        sgB.setBounds(800, 30, 100, 25);
        sgB.setBackground(Color.ORANGE);
        sgB.setFont(new Font("System", Font.BOLD, 16));
        sgB.setFocusable(false);
        panel.add(sgB);

        dlB = new JButton("Delete User");
        dlB.setBounds(700, 440, 150, 25);
        dlB.setBackground(Color.ORANGE);
        dlB.setFont(new Font("System", Font.BOLD, 16));
        dlB.setFocusable(false);
        panel.add(dlB);

        addB = new JButton("ADD User");
        addB.setBounds(100, 440, 150, 25);
        addB.setBackground(Color.ORANGE);
        addB.setFont(new Font("System", Font.BOLD, 16));
        addB.setFocusable(false);
        panel.add(addB);


        table = new JTable();
        model = new DefaultTableModel();
        model.setColumnIdentifiers(column);

        table.setModel(model);
        table.setRowHeight(30);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);
        table.getColumnModel().getColumn(0).setPreferredWidth(120);
        table.getColumnModel().getColumn(1).setPreferredWidth(120);
        table.getColumnModel().getColumn(2).setPreferredWidth(200);
        table.getColumnModel().getColumn(3).setPreferredWidth(200);
        table.getColumnModel().getColumn(4).setPreferredWidth(200);


        scroll = new JScrollPane(table);
        scroll.setBounds(100, 120, 750, 300);
        panel.add(scroll);

        String file = "Data/user.txt";
        String temp = "Data/temp.txt";

        try {
            BufferedReader reader = new BufferedReader(new FileReader(file));
            int totalLines = 0;
            while (reader.readLine() != null)
                totalLines++;
            reader.close();

            for (int i = 0; i < totalLines; i++) {
                String line = Files.readAllLines(Paths.get(file)).get(i);
                String x = line.substring(0, 4);
                if (x.equals("User")) {
                    rows[0] = Files.readAllLines(Paths.get(file)).get(i).substring(12);
                    rows[1] = Files.readAllLines(Paths.get(file)).get((i + 1)).substring(11);
                    rows[2] = Files.readAllLines(Paths.get(file)).get((i + 2)).substring(8);
                     rows[3] = Files.readAllLines(Paths.get(file)).get((i + 3)).substring(10);
                     rows[4] = Files.readAllLines(Paths.get(file)).get((i + 4)).substring(10);

                    model.addRow(rows);
                }
            }
        } catch (Exception e) {
            System.out.println(e);
        }

        dlB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {

                if (table.getSelectionModel().isSelectionEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please select a user to delete", "Warning!",
                            JOptionPane.WARNING_MESSAGE);
                } else {
                    String removeUser = table.getModel().getValueAt(table.getSelectedRow(), 0).toString();

                    File oldFile = new File(file);
                    File newFile = new File(temp);

                    int q = 0;

                    try {

                        BufferedReader reader = new BufferedReader(new FileReader(file));
                        int totalLines = 0;
                        while (reader.readLine() != null)
                            totalLines++;
                        reader.close();

                        for (int i = 0; i < totalLines; i++) {
                            String line = Files.readAllLines(Paths.get(file)).get(i);
                            String x = line.substring(0, 4);
                            if (x.equals("User")) {
                                String userName = Files.readAllLines(Paths.get(file)).get(i);
                                if (userName.substring(12).equals(removeUser)) {
                                    q = i;
                                }
                            }
                        }
                    } catch (Exception ex) {
                        return;
                    }

                    try {

                        FileWriter fw = new FileWriter(temp, true);
                        BufferedWriter bw = new BufferedWriter(fw);
                        PrintWriter pw = new PrintWriter(bw);

                        FileReader fr = new FileReader(file);
                        BufferedReader br = new BufferedReader(fr);

                        BufferedReader reader = new BufferedReader(new FileReader(file));
                        int totalLines = 0;
                        while (reader.readLine() != null)
                            totalLines++;
                        reader.close();

                        for (int j = 0; j < totalLines; j++) {
                            String line = Files.readAllLines(Paths.get(file)).get(j);
                            String x = line.substring(0, 4);

                            if (q != 0 && (j == q || j == (q + 1) || j == (q + 2) || j == (q + 3) || j == (q + 4)
                                    || j == (q + 5))) {
                                String userName = Files.readAllLines(Paths.get(file)).get(j);
                                pw.println("#Removed! " + userName);
                            } else {
                                String userName = Files.readAllLines(Paths.get(file)).get(j);
                                pw.println(userName);
                            }
                        }
                        pw.flush();
                        pw.close();
                        fr.close();
                        br.close();
                        bw.close();
                        fw.close();

                    } catch (Exception ex) {
                        System.out.print(ex);
                    }

                    oldFile.delete();
                    File dump = new File(file);
                    newFile.renameTo(dump);

                    new AdminDashBoard1(textField1);
                    frame.setVisible(false);
                }
            }
        });
        sgB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == sgB) {
                    new Login();
                    frame.setVisible(false);
                }
            }
        });
        addB.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                if (e.getSource() == addB) {
                    new Signup();
                    frame.setVisible(false);
                }
            }
        });
    }
}
