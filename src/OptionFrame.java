import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class OptionFrame extends JFrame implements ActionListener {

    JButton addButton, searchButton;

    OptionFrame() {
        this.setTitle("Student Management System");
        this.setSize(300, 220);
        this.setLayout(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        addButton = new JButton("Add New Student");
        addButton.setBounds(50, 30, 200, 50);
        addButton.addActionListener(this);

        searchButton = new JButton("Search Student");
        searchButton.setBounds(50, 100, 200, 50);
        searchButton.addActionListener(this);

        this.add(addButton);
        this.add(searchButton);

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == addButton) {
            //Locks the window
            this.setEnabled(false);
            new AddStudent(this);
        }
        if (e.getSource() == searchButton) {
            this.setEnabled(false);
            new SearchStudentFrame(this);
        }
    }
}

