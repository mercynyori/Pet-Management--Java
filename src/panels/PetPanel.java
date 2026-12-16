package panels;

import helper.FormDialog;
import system.Pet;
import system.User;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

public class PetPanel extends JPanel {

    private final User user;
    private final JComboBox<Pet> petBox = new JComboBox<>();
    private final JLabel info = new JLabel();

    //constructor
    public Pet PetPanel(User user, Runnable onChange) {
        this.user = user;
        setLayout(new BorderLayout(4, 4));
        setBorder(new TitledBorder("My Pet's Profile"));

        // buttons
        JButton addButton = new JButton("Add Pet");
        addButton.addActionListener(e -> addingPet(onChange));
        //removing
        JButton removeButton = new JButton("Remove Pet");
        removeButton.addActionListener(e -> {
            Pet pet = getSelectedPet();
            if (pet != null) {
                user.getPets().remove(pet);
                reloadingPets();
            }
        });
        // layput and scrolling panel
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(addButton);
        buttons.add(removeButton);

        add(petBox, BorderLayout.NORTH);
        add(info, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        // choose a pet and everything changes
        petBox.addActionListener(e -> onChange.run());

        public Pet getSelectedPet () {
            return (Pet) petBox.getSelectedItem();
        }

        /** Refills the dropdown from the user's pet list. */
        public void reloadingPets () {
            petBox.removeAllItems();
            for (Pet p : user.getPets()) petBox.addItem(p);
            petBox.setSelectedIndex(user.getPets().isEmpty() ? -1 : 0);
            refreshing();
        }

        private void addPet (Runnable onChange){
            String[] v = FormDialog.ask(this, "Add Pet", "Name", "Species", "Breed", "Age (years)", "Weight (kg)");
            if (v == null) return;
            try {
                user.addPet(new Pet(v[0], v[1], v[2], Integer.parseInt(v[3]), Double.parseDouble(v[4])));
                reloadingPets();
                petBox.setSelectedIndex(user.getPets().size() - 1);   // select the new pet
            } catch (NumberFormatException e) {
                FormDialog.showError(this, "Weight and age must be numbers.");
            }
        }
        // refreshing the rows
        public void refresh () {
            Pet pet = getSelectedPet();
            info.setText(pet == null ? "click Add Pet"
                    : "<html>Name: " + pet.getName() + "<br>Breed: " + pet.getBreed()
                    + "<br>Age: " + pet.getAge() + " yrs<br>Weight: " + pet.getWeight() + " kg</html>" + "<br>Type: " + pet.getType());
        }

    }
}

