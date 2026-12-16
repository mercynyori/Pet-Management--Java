package panels;

import system.Pet;
import system.User;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class UserPanel extends JPanel {

    private final User user;
    private final JLabel info = new JLabel();

    public UserPanel(User user) {
        this.user = user;
        setLayout(new BorderLayout());
        setBorder(new TitledBorder("Owner Profile"));
        add(info, BorderLayout.CENTER);
    }

    // re-reads the inputs and updates them
    public void refresh() {
        info.setText("<html><b>" + user.getName() + "</b>"
                + "<br>Email: " + user.getEmail()
                + "<br>Phone: " + user.getPhone_number()
                + "<br>Gender: " + user.getGender()
                + "<br>Pets: " + user.getPets().size() + "</html>");
    }

}


