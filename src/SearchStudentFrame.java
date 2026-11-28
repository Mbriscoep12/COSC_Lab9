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
import java.util.ArrayList;

public class SearchStudentFrame extends JFrame implements ActionListener {

    OptionFrame parent;
    JTextField idField, fnField, lnField, addField, adviserField;
    JButton searchButton, updateButton, closeButton;
    String foundId = "";

    SearchStudentFrame(OptionFrame parent) {

        this.parent = parent;
        this.setTitle("Search Student");
        this.setSize(350, 450);
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

        JLabel l0 = new JLabel("Student ID:");
        JLabel l1 = new JLabel("First name:");
        JLabel l2 = new JLabel("Last name:");
        JLabel l3 = new JLabel("Address:");
        JLabel l4 = new JLabel("Adviser:");
        l0.setBounds(20, 20, 90, 25);
        l1.setBounds(20, 130, 90, 25);
        l2.setBounds(20, 180, 90, 25);
        l3.setBounds(20, 230, 90, 25);
        l4.setBounds(20, 280, 90, 25);

        idField = new JTextField();
        fnField = new JTextField();
        lnField = new JTextField();
        addField = new JTextField();
        adviserField = new JTextField();
        idField.setBounds(120, 20, 190, 25);
        fnField.setBounds(120, 130, 190, 25);
        lnField.setBounds(120, 180, 190, 25);
        addField.setBounds(120, 230, 190, 25);
        adviserField.setBounds(120, 280, 190, 25);

        //Options
        searchButton = new JButton("Search");
        searchButton.setBounds(120, 60, 110, 35);
        searchButton.addActionListener(this);

        updateButton = new JButton("Update");
        updateButton.setBounds(40, 340, 110, 40);
        updateButton.addActionListener(this);

        closeButton = new JButton("Close");
        closeButton.setBounds(180, 340, 110, 40);
        closeButton.addActionListener(this);

        this.add(l0); this.add(l1); this.add(l2); this.add(l3); this.add(l4);
        this.add(idField); this.add(fnField); this.add(lnField);
        this.add(addField); this.add(adviserField);
        this.add(searchButton);
        this.add(updateButton);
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
        parent.setEnabled(true);
        parent.toFront();
        this.dispose();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == closeButton) {
            closeWindow();
        }

        // ---------- SEARCH ----------
        if (e.getSource() == searchButton) {
            String id = idField.getText().trim();
            boolean found = false;

            try {
                File f = new File("students.txt");
                if (f.exists()) {
                    BufferedReader br = new BufferedReader(new FileReader(f));
                    String line;
                    while ((line = br.readLine()) != null) {
                        String[] parts = line.split(";");
                        if (parts.length >= 5 && parts[3].equals(id)) {
                            fnField.setText(parts[0]);
                            lnField.setText(parts[1]);
                            addField.setText(parts[2]);
                            adviserField.setText(parts[4]);
                            foundId = parts[3];
                            found = true;
                        }
                    }
                    br.close();
                }
            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }

            if (!found) {
                foundId = "";
                fnField.setText("");
                lnField.setText("");
                addField.setText("");
                adviserField.setText("");
                JOptionPane.showMessageDialog(this, "Student not found.");
            }
        }

        // ---------- UPDATE ----------
        if (e.getSource() == updateButton) {
            if (foundId.equals("")) {
                JOptionPane.showMessageDialog(this, "Search for a student first.");
                return;
            }

            String fn = fnField.getText().trim();
            String ln = lnField.getText().trim();
            String add = addField.getText().trim();
            String adviser = adviserField.getText().trim();

            if (fn.equals("") || ln.equals("") || add.equals("") || adviser.equals("")) {
                JOptionPane.showMessageDialog(this, "Please fill in all the fields.");
                return;
            }
            if ((fn + ln + add + adviser).contains(";")) {
                JOptionPane.showMessageDialog(this, "Please don't use ';' in the fields.");
                return;
            }

            try {
                File f = new File("students.txt");

                //Reads file
                ArrayList<String> lines = new ArrayList<String>();
                BufferedReader br = new BufferedReader(new FileReader(f));
                String line;
                while ((line = br.readLine()) != null) {
                    lines.add(line);
                }
                br.close();

                //Looks for students
                for (int i = 0; i < lines.size(); i++) {
                    String[] parts = lines.get(i).split(";");
                    if (parts.length >= 5 && parts[3].equals(foundId)) {
                        lines.set(i, fn + ";" + ln + ";" + add + ";" + foundId + ";" + adviser);
                    }
                }

                //Writes to file
                FileWriter fw = new FileWriter(f);
                for (int i = 0; i < lines.size(); i++) {
                    fw.write(lines.get(i) + "\n");
                }
                fw.close();

                JOptionPane.showMessageDialog(this, "Student updated!");

            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }
}

