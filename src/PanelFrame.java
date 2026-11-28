import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PanelFrame extends JFrame implements ActionListener {

    JTextField userField;
    JPasswordField passField;
    JButton loginButton;
    JLabel message;

    PanelFrame() {
        this.setTitle("Login");
        this.setSize(350, 250);
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(30, 30, 80, 25);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(30, 70, 80, 25);

        userField = new JTextField();
        userField.setBounds(120, 30, 180, 25);

        passField = new JPasswordField();
        passField.setBounds(120, 70, 180, 25);

        loginButton = new JButton("Login");
        loginButton.setBounds(120, 110, 100, 30);
        loginButton.addActionListener(this);

        message = new JLabel("");
        message.setBounds(30, 155, 280, 25);

        this.add(userLabel);
        this.add(passLabel);
        this.add(userField);
        this.add(passField);
        this.add(loginButton);
        this.add(message);

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == loginButton) {
            String username = userField.getText();
            String password = new String(passField.getPassword());
            boolean loginOk = false;

            try {
                File f = new File("users.txt");

                // if there is no users file yet, make one with a default account
                if (!f.exists()) {
                    FileWriter fw = new FileWriter(f);
                    fw.write("admin;admin\n");
                    fw.close();
                }

                // go through the file line by line and look for a match
                BufferedReader br = new BufferedReader(new FileReader(f));
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split(";");
                    if (parts.length == 2 && parts[0].equals(username) && parts[1].equals(password)) {
                        loginOk = true;
                    }
                }
                br.close();

            } catch (IOException ex) {
                System.out.println(ex.getMessage());
            }

            if (loginOk) {
                new OptionFrame();
                this.dispose();
            } else {
                message.setText("Wrong username or password");
            }
        }
    }
}