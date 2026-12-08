package panels;

import com.sun.nio.sctp.Notification;
import system.EmailNotification;
import system.SMSNotifications;
import system.User;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;
/*
This holds the upcoming part / reminder in the GUI
and holds vaccinations, appointments, medications of the pets
and also holds and controls notifications part of the GUI
 */

public class ServicesPanel extends JPanel {
    // declarations
    private User user; // to know the user who is using it
    private DefaultListModel<String> listmodel = new DefaultListModel<>(); // list of stuff for the JList
    private final Notification email = new EmailNotification();
    private final Notification sms = new SMSNotifications();

    // contructor that has the user as the parameter
    public ServicesPanel(User user) {
        this.user = user;
        setLayout(new BorderLayout(4,4 ));
        setBorder(new TitledBorder("Upcoming Reminders(7 days)"));

    // creating a button for the services
        JButton send = new JButton("Sending emails and sms");
        // listen to the action of clicking the buttons
        send.addActionListener(e -> sendNotifications());
        // Pane is for scrolling through and this list is to displaying
        add(new JScrollPane(new JList<>(listmodel)), BorderLayout.CENTER);
        add(send,BorderLayout.SOUTH);










        };



    }
}
