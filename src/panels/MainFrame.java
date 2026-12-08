package panels;

import system.User;

import javax.swing.*;
import java.awt.*;

import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
/*
this is the main window that controls where the rest of the panel will
stay and look like in the GUI(basically the manager of the GUI) - IT doesnt do anything
 */

public class MainFrame extends JPanel {
    // we will start by declaring the panels (attributes)
    private AppointmentsPanel AppointmentsPanel;
    private FoodPanel FoodPanel;
    private MedicationPanel MedicationPanel;
    private PetPanel PetPanel;
    private ServicesPanel ServicesPanel;
    private UserPanel userpanel;
    private VaccinationsPanel vaccinationsPanel;

    // contructor to setup the window
  //  public MainFrame(User user){
       // super("Pet management System");
       // setDefaultCloseOperation(EXIT_ON_CLOSE);
       // setSize(950, 700);
      //  setLocationRelativeTo(null);
      //  setLayout(new BorderLayout(8, 8));

    //}
}
