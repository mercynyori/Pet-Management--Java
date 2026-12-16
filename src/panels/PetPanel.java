package panels;

import helper.FormDialog;
import system.Pet;
import system.User;

import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;

import static java.time.zone.ZoneRulesProvider.refresh;

public class PetPanel extends JPanel {
    private final User user;
    private final JComboBox<Pet> petBox = new JComboBox<>();
    private final JLabel info = new JLabel();

    public PetPanel(User user, Runnable onChange) {
        this.user = user;
        setLayout(new BorderLayout(4, 4));
        setBorder(new TitledBorder("Pet Profile"));

        JButton addButton = new JButton("Add Pet");
        addButton.addActionListener(e -> addPet(onChange));
        JButton removeButton = new JButton("Remove Pet");
        removeButton.addActionListener(e -> {
            Pet pet = getSelectedPet();
            if (pet != null) { user.getPets().remove(pet); reloadPets(); }
        });
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(addButton);
        buttons.add(removeButton);

        add(petBox, BorderLayout.NORTH);
        add(info, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        petBox.addActionListener(e -> onChange.run());   // choosing another pet refreshes everything
    }

    /** The pet currently chosen in the dropdown (null if there are none). */
    public Pet getSelectedPet() {
        return (Pet) petBox.getSelectedItem();
    }

    //refills the dropdown of the user(refreshing)
    public void reloadPets() {
        petBox.removeAllItems();
        for (Pet p : user.getPets()) petBox.addItem(p);
        petBox.setSelectedIndex(user.getPets().isEmpty() ? -1 : 0);
        refresh();
    }

    // updates the selected things for the pet
    public void refresh() {
        Pet pet = getSelectedPet();
        info.setText(pet == null ? " click Add Pet to add pet"
                : "<html>Name: " + pet.getName()
                + "<br>Type: " + pet.getType()
                + "<br>Breed: " + pet.getBreed()
                + "<br>Weight: " + pet.getWeight()
                + " kg"
                + "<br>Age: " + pet.getAge()
                + "</html>");
    }
 // adding pets
    private void addPet(Runnable onChange) {
        String[] v = FormDialog.ask(this,
                "Add Pet",
                "Name",
                "Type",
                "Weight(kg)",
                "Breed",
                "Age (years)"
                );

        // error handling
        if (v == null)
            return;
        try {user.addPet(new Pet(
                    v[0],
                    v[1],
                    Float.parseFloat(v[2]),
                    v[3],
                    Integer.parseInt(v[4])));

            reloadPets();

            // this selected the new selected pett
            petBox.setSelectedIndex(user.getPets().size() - 1);

        } catch (NumberFormatException e) {
            FormDialog.showError(this,
                    "Weight and Age  must be in numbers.");
        }
    }
}








