package panels;

import helper.FormDialog;
import system.Medications;
import system.Pet;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.function.Supplier;

public class MedicationPanel extends JPanel {

    //which is pet is selected this tell us
    private  final Supplier<Pet> petSupplier;
    //after a change which window to refresh
    private final Runnable onChange;

    private final DefaultTableModel model = new DefaultTableModel(new String[]{
            "Medication name ", "Description", "date", "Frequency"}, 0) {
        // inherited method make sure no chnages r done directly
        @Override public boolean isCellEditable(int row, int col) {
            return false;
        }
    };

    // main table creation
    private final JTable thetable = new JTable(model);

    // constructors
    public MedicationPanel(Supplier<Pet> petSupplier, Runnable onChange) {
        this.petSupplier = petSupplier;
        this.onChange = onChange;
        // buttons
        JButton addButton = new JButton("Add");
        addButton.addActionListener(e -> addItem());
        JButton removeButton = new JButton("Remove Selected");
        removeButton.addActionListener(e -> removeItem());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(addButton);
        buttons.add(removeButton);
        // position
        setLayout(new BorderLayout());
        add(new JScrollPane(thetable), BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

        // adding  selected rows
        private void addItem() {
            Pet pet = petSupplier.get();

            // check the pet
            if (pet == null) {
                FormDialog.showError(this, "Please add a pet first.");
                return;
            }

            String[] v = FormDialog.ask(this,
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
            pet.getMedications().add(new Medications(
                            v[0],
                            v[1],
                    LocalDate.parse(v[4]).atStartOfDay())
            );

            onChange.run();
        }

        // removing selected rows
        private void removeItem() {
            Pet pet = petSupplier.get();
            int row = thetable.getSelectedRow();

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

