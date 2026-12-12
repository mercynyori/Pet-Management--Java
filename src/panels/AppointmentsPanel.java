package panels;

import helper.FormDialog;
import system.Appointments;
import system.Pet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.function.Supplier;

    public class AppointmentsPanel extends JPanel {

        // retrieves the pet supplied when we use he get()
        private Supplier<Pet> petSupplier;
        // make it executable
        private final Runnable onChange;

        // we are creating the table for GUI and initiallly we have 0 rows
        private final DefaultTableModel model = new DefaultTableModel(new String[]{
                "Reason", "Date", "Venue","Description"}, 0) {

            /*
            i didnt want pple to change the table by double clicking
            so i overideded the method and added my own implementations
             */

            @Override
            public boolean isCellEditable(int row, int col) {
                return false; }
        };
           // making the final table
        private final JTable theTable = new JTable(model);


        // contructor with the supplier as the parameter and the runnable
        public AppointmentsPanel(Supplier<Pet> petSupplier, Runnable onChange) {
            this.petSupplier = petSupplier;
            this.onChange = onChange;

           // creatting the buttons for the appointments panel
            JButton addingButton = new JButton("Add");
            // listen to the action
            addingButton.addActionListener(e -> addingItem());
            // make a remove item butoon and action that listens to the clicking
            JButton removingButton = new JButton("Removing the selected appointment");
            removingButton.addActionListener(e -> removingItem());

            /*
             the  panel here the flowlayout makes
              the remove and add next to each other starting left
              we adding the buttons to buttons to make sure
              the user can add and remove
             */
            JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
            buttons.add(addingButton);
            buttons.add(removingButton);

            /*
             make sure the main layout is center
             and the panel south
             */
            setLayout(new BorderLayout());
            add(new JScrollPane(theTable), BorderLayout.CENTER);
            add(buttons, BorderLayout.SOUTH);
        }
        // methods

        // this allow the user to clck the button nad remove an item
        private void removingItem() {
            Pet pet = petSupplier.get();
            int row = theTable.getSelectedRow();

            if (pet == null || row < 0)
                return;

            pet.getAppointments().remove(row);
            onChange.run();
        }

        // allows one to refresh the list
        private void refresh(){
                model.setRowCount(0);
                Pet pet = petSupplier.get();
                // check if there is nothing snd returnd nothing
                if (pet == null)
                    return;

                // loops through the list and gets them back
                for (Appointments a : pet.getAppointments())
                    model.addRow(new Object[]{a.getName(),
                            a.getDate(),
                            a.getvenue(),
                            a.getDate(),
                            a.getDescription()});
            }
        }


        private void addingItem(){
                Pet pet = petSupplier.get(); // petsupplier referes to the one selected

               // error handling (if not there
                if (pet == null) {
                    FormDialog.showError(
                            this, "Please add or choose a pet first to continue.");
                    return;
                }

                /*
                asking the dialog to open the ask() asks
                the user to put in the requirements
                returns an array v[0]- the appointments
                 */
                String[] v = FormDialog.ask(this,
                        "Please add Appointment",
                        "Reason",
                        "Date (YYYY-MM-DD)",
                        "Venue",
                        "Description");
                // if not it stops - user cancelled
                if (v == null)
                    return;
                // cahnging the format of the dat
                LocalDate date = FormDialog.parseDate(this, v[1]);
                if (date == null)
                    return;
                /*
                gets the appointmets  of the pet and adds it to the dialog
                and forms a new object
                 */
                pet.getAppointments().add(new Appointments(v[0], date, v[2], v[3], v[4]));
                onChange.run();
            }
        }






