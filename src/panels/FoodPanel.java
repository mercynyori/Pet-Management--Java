package panels;
/*
Here we have the food thta the pets eat
the grams and maybe the monthly costs
 */

import helper.FormDialog;
import system.Food;
import system.Pet;
import system.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.function.Supplier;
/*
Supplier and runnable is java functional interface
 */

public class FoodPanel extends JPanel {
    private User user;
    // get the currently selected pet get()
    private Supplier<Pet> petSupplier;
    // executable
    private Runnable onChange;
    // made the table that will appear on the GUI
    private final DefaultTableModel model = new DefaultTableModel(new String[]{
            "type", "amount_of_food", "food_expiration", "allergies"}, 0) {
        //user to use form to change the content not directly
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }

    };
    // making the final table
    private final JTable theTable = new JTable(model);

    //contructor
    public FoodPanel(User user, Supplier<Pet> petSupplier, Runnable onChange) {
        this.user = user;
        this.petSupplier = petSupplier;
        this.onChange = onChange;

        // creatting the buttons for the food panel
        JButton addingButton = new JButton("Add");
        // listen to the action
        addingButton.addActionListener(e -> addingItem());
        // make a remove item butoon and action that listens to the clicking
        JButton removingButton = new JButton("Removing the selected appointment");
        removingButton.addActionListener(e -> removingItem());

            /*
              the flowlayout makes the remove and add next to each other starting left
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

        // methods
        // allows us to add a utem on the food part
        private void addingItem () {
            Pet pet = petSupplier.get();

            // check pet selected
            if (pet == null) {
                FormDialog.showError(this, "Please select a pet first.");
                return;
            }
            // tell the form to open and do this
            String[] v = FormDialog.ask(
                    this,
                    "Add Food",
                    "Food name",
                    " type",
                    "amount_of_food",
                    "food_expiration",
                    "allergies");
            if (v == null)
                return;
            // error handling
            try {
                pet.getFoods().add(new Food(
                        v[0],
                        v[1],
                        Double.parseDouble(v[2]),
                        FormDialog.parseDate(this, v[3]),
                        v[4]));

                onChange.run();
            } catch (NumberFormatException e) {
                FormDialog.showError(this, "The amount needs to be in numbers");
            }
        }

        // removing items from the food panel
        private void removeItem () {
            Pet pet = petSupplier.get();
            int row = theTable.getSelectedRow();
            // checking error
            if (pet == null || row < 0)
                return;

            pet.getFoods().remove(row);
            onChange.run();
        }

        public void refresh () {
            model.setRowCount(0);
            Pet pet = petSupplier.get();
            if (pet != null)
                for (Food f : pet.getFoods())
                    model.addRow(new Object[]{f.getAllergies(), f.getAmount_of_food(), f.getFood_expiration(), f.getType()});

        }
    }
}






