package panels;

import system.User;

import javax.swing.*;
import java.awt.*;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
/*
this is the main window that controls where the rest of the panel will
stay and look like in the GUI(basically the manager of the GUI) - IT doesnt do anything
 */

public class MainFrame extends JFrame {
    // we will start by declaring the panels (attributes)
    private final UserPanel userPanel;
    private final PetPanel petPanel;
    private final ServicesPanel servicesPanel;
    private final VaccinationsPanel vaccinationPanel;
    private final MedicationPanel medicationPanel;
    private final AppointmentsPanel appointmentsPanel;
    private final FoodPanel foodPanel;

    public MainFrame(User user) {
        super("Pet Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(950, 700);
        setLocationRelativeTo(null);   // centre on screen
        setLayout(new BorderLayout(8, 8));


        // creates the GUI panels the 3 main ones
        userPanel = new UserPanel(user);
        petPanel = new PetPanel(user, this::refreshAll);
        servicesPanel = new ServicesPanel(user);

        /*
        // the tabs ask petPanel which pet is selected
        ::refreshAll this part shows that sm has changed on the GUI
        they ask the pet whcih panel has been selected
         */

        vaccinationPanel = new VaccinationsPanel(petPanel::getSelectedPet, this::refreshAll);
        medicationPanel = new MedicationPanel(petPanel::getSelectedPet, this::refreshAll);
        appointmentsPanel = new AppointmentsPanel(petPanel::getSelectedPet, this::refreshAll);
        foodPanel = new FoodPanel(user, petPanel::getSelectedPet, this::refreshAll);

        // the rows at the top
        JPanel top = new JPanel(new GridLayout(1, 3, 8, 8));
        top.setBorder(BorderFactory.createEmptyBorder(8, 8, 0, 8));
        top.add(userPanel);
        top.add(petPanel);
        top.add(servicesPanel);
        add(top, BorderLayout.NORTH);

        //the bottom rows
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Vaccinations", vaccinationPanel);
        tabs.addTab("Medications", medicationPanel);
        tabs.addTab("Appointments", appointmentsPanel);
        tabs.addTab("Food", foodPanel);
        add(tabs, BorderLayout.CENTER);
        // showing everything the first time
        petPanel.reloadPets();
    }

    //every panel to read the contents and come back
    private void refreshAll() {
        userPanel.refresh();
        petPanel.refresh();
        servicesPanel.refresh();
        vaccinationPanel.refresh();
        medicationPanel.refresh();
        appointmentsPanel.refresh();
        foodPanel.refresh();
    }
}

