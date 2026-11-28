import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class AddStudent extends JFrame implements ActionListener {

    OptionFrame parent;
    JTextField tf1, tf2, tf3, tf4, tf5;
    JButton saveButton, closeButton;

    AddStudent(OptionFrame parent) {
        this.parent = parent;

        this.setTitle("Add New Student");
        this.setSize(350, 400);
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JLabel l1 = new JLabel("First name:");
        JLabel l2 = new JLabel("Last name:");
        JLabel l3 = new JLabel("Address:");
        JLabel l4 = new JLabel("Student ID:");
        JLabel l5 = new JLabel("Adviser:");
        l1.setBounds(20, 20, 90, 25);
        l2.setBounds(20, 70, 90, 25);
        l3.setBounds(20, 120, 90, 25);
        l4.setBounds(20, 170, 90, 25);
        l5.setBounds(20, 220, 90, 25);

        tf1 = new JTextField();
        tf2 = new JTextField();
        tf3 = new JTextField();
        tf4 = new JTextField();
        tf5 = new JTextField();
        tf1.setBounds(120, 20, 190, 25);
        tf2.setBounds(120, 70, 190, 25);
        tf3.setBounds(120, 120, 190, 25);
        tf4.setBounds(120, 170, 190, 25);
        tf5.setBounds(120, 220, 190, 25);
        //Options
        saveButton = new JButton("Save");
        saveButton.setBounds(40, 290, 110, 40);
        saveButton.addActionListener(this);

        closeButton = new JButton("Close");
        closeButton.setBounds(180, 290, 110, 40);
        closeButton.addActionListener(this);

        this.add(l1); this.add(l2); this.add(l3); this.add(l4); this.add(l5);
        this.add(tf1); this.add(tf2); this.add(tf3); this.add(tf4); this.add(tf5);
        this.add(saveButton);
        this.add(closeButton);


        this.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                closeWindow();
            }
        });

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    void closeWindow() {
        //Unlocks window
        parent.setEnabled(true);
        parent.toFront();
        this.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == closeButton) {
            closeWindow();
        }

        if (e.getSource() == saveButton) {
            String fn = tf1.getText().trim();
            String ln = tf2.getText().trim();
            String add = tf3.getText().trim();
            String id = tf4.getText().trim();
            String adviser = tf5.getText().trim();

            // Checks if anything is empty
            if (fn.equals("") || ln.equals("") || add.equals("") || id.equals("") || adviser.equals("")) {
                JOptionPane.showMessageDialog(this, "Please fill in all the fields.");
                return;
            }
            String all = fn + ln + add + id + adviser;
            if (all.contains(";")) {
                JOptionPane.showMessageDialog(this, "Please don't use ';' in the fields.");
                return;
            }

            try {
                File f = new File("students.txt");

                // check if this student id is already in the file
                boolean exists = false;
                if (f.exists()) {
                    BufferedReader br = new BufferedReader(new FileReader(f));
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] parts = line.split(";");
                        if (parts.length >= 5 && parts[3].equals(id)) {
                            exists = true;
                        }
                    }
                    br.close();
                }

                if (exists) {
                    JOptionPane.showMessageDialog(this, "That student ID already exists.");
                } else {
                    // true = append mode, so old records are kept
                    FileWriter fw = new FileWriter(f, true);
                    fw.write(fn + ";" + ln + ";" + add + ";" + id + ";" + adviser + "\n");
                    fw.close();

                    JOptionPane.showMessageDialog(this, "Student saved!\n" + f.getAbsolutePath());
                    tf1.setText("");
                    tf2.setText("");
                    tf3.setText("");
                    tf4.setText("");
                    tf5.setText("");
                }
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}

