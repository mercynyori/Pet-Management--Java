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
        addingButton.addActionListener(e -> addItem());
        // make a remove item butoon and action that listens to the clicking
        JButton removingButton = new JButton("Removing the selected appointment");
        removingButton.addActionListener(e -> removeItem());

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
    }
   // methods
    // refills the dropdown
    public void refresh() {
        model.setRowCount(0);
        Pet pet = petSupplier.get();
        if (pet != null)
            for (Food f : pet.getFoods())
                model.addRow(new Object[]{f.getType(), f.getAmount_of_food(), f.getFood_expiration(), f.getAllergies(),
                        });
    }

    // add the items of the selected pets
    private void addItem() {
        Pet pet = petSupplier.get();
        // show error from the helper class
        if (pet == null) { FormDialog.showError(this, "Select a pet first.");
            return;
        }
        String[] v = FormDialog.ask(this, "Add Food Stuff", "Food type", "amount of food", "food expirations", "allergies");
        //error handling
        if (v == null) return;
        try {
            pet.getFoods().add(new Food(v[0], Float.parseFloat(v[1]),(v[2]),(v[3])));
            onChange.run();
        } catch (NumberFormatException e) {
            FormDialog.showError(this, "Grams, price and bag size must be numbers.");
        }
    }
// removing items on the dropdown
    private void removeItem() {
        Pet pet = petSupplier.get();
        int row = theTable.getSelectedRow();
        if (pet == null || row < 0)
            return;

        pet.getFoods().remove(row);
        onChange.run();
    }

}












