package panels;

import com.sun.nio.sctp.Notification;
import system.*;

import javax.swing.*;
import javax.swing.border.Border;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.time.LocalDate;

import static jdk.internal.org.jline.utils.Colors.s;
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
        setLayout(new BorderLayout(4, 4));
        setBorder(new TitledBorder("Upcoming Reminders(7 days)"));

        // creating a button for the services
        JButton send = new JButton("Sending emails and sms");
        // listen to the action of clicking the buttons
        send.addActionListener(e -> sendNotifications());
        // Pane is for scrolling through and this list is to displaying
        add(new JScrollPane(new JList<>(listmodel)), BorderLayout.CENTER);
        add(send, BorderLayout.SOUTH);
    }

    // service that are done within 7 days reminders
    private boolean isUpcoming(Services s) {
        LocalDate today = LocalDate.now();
        if(s.getDate().isBefore(today.atStartOfDay()))
            return false;
        if (s.getDate().isAfter(today.plusDays(7).atStartOfDay())) {
            return false;
        }
        return true;
    }
    // method that holds both the sms and email sending to user
    private void sendChannelNotifications(Services s) {
        s.setReminder(sms, user.getPhone_number());
        s.setReminder(email, user.getEmail());
    }

    // this method is the one resposible for sending notifications
    private void sendNotifications() {
        int count = 0;
        /*
        this is an enhanced loop we are simply saying loop through
        the pets that belongs to this user
        the service is looping through all  the services of the pets
        its a loop inside a loop
         */
        for (Pet pet : user.getPets())
            for (Services s : pet.getallServices()) ;
        if (isUpcoming(s)) {
            sendChannelNotifications(s);
        }
        JOptionPane.showMessageDialog(this, count == 0 ? "Nothing to send."
                : count + " reminder(s) sent.\n(See the console output.)");
    }

    // after refreshing we rebuilt it to thsi
    public void refreshing(){
        listmodel.clear();
        for (Pet pet : user.getPets()) {
            for (Services s : pet.getallServices()) {
                if (!isUpcoming(s)) continue;
                String when = s.getDate().equals(LocalDate.now()) ? "Today" : s.getDate().toString();
                listmodel.addElement(when + " - " + pet.getName() + ": " + s.getDescription() + " (" + s.getName() + ")");
            }
        }
        if (listmodel.isEmpty()) listmodel.addElement("There are currently no reminders for next 7 days");
    }


    }





