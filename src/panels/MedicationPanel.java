package panels;

import helper.FormDialog;
import system.Medications;
import system.Pet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.function.Supplier;

public class MedicationPanel extends JPanel {

    private final Supplier<Pet> petSupplier;
    private final Runnable onChange;
    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"Medication", "Name", "description", "Frequency", "date"}, 0) {

        // not to be able to change this directly
        @Override
        public boolean isCellEditable(int row, int col) {
            return false;
        }
        // the final table
        private final JTable table = new JTable(model);
        // constructor
        public MedicationPanel(Supplier<Pet> petSupplier, Runnable onChange) {
            this.petSupplier = petSupplier;
            this.onChange = onChange;

            JButton addButton = new JButton("Add");
            addButton.addActionListener(e -> addingItem());
            //remove item buttons
            JButton removeButton = new JButton("Remove Selected");
            removeButton.addActionListener(e -> removingItem());
            //buttons
            JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
            buttons.add(addButton);
            buttons.add(removeButton);

            setLayout(new BorderLayout());
            add(new JScrollPane(table), BorderLayout.CENTER);
            add(buttons, BorderLayout.SOUTH);
        }

        // adding  selected rows
        private void addingItem() {
            Pet pet = petSupplier.get();

            // check the pet
            if (pet == null) {
                FormDialog.showError(this, "Please add a pet first.");
                return;
            }

            String[] v = FormDialog.ask(
                    this,
                    "Add Medication",
                    "Medication",
                    "Name",
                    "Description",
                    "Frequency",
                    "Date");

            if (v == null)
                return;
            LocalDate date = FormDialog.parseDate(this, v[1]);
            if (date == null)
                return;
            pet.getMedications().add(new Medications(v[0], date, v[2], v[3], v[4]));
            onChange.run();

        };

        // removing selected rows
        private void removingItem() {
            Pet pet = petSupplier.get();
            int row = table.getSelectedRow();

            if (pet == null || row < 0)
                return;
            pet.getMedications().remove(row);
            onChange.run();
        }
        // clears and refills depending on the selected pet
        public void refresh() {
            model.setRowCount(0);
            Pet pet = petSupplier.get();
            if (pet == null) return;
            for (Medications m : pet.getMedications()) model.addRow(
                    new Object[]{m.getName(), m.getDescription(), m.getDate(), m.getFrequency()});
        }

    };
}
