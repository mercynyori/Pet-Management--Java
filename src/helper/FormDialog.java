package helper;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
/*
This is a helper that is shared across all the GUI Panels
that meaning the code is not copied everywhere
it has like input forms and show error messages
 */

public class FormDialog {

    public static String[] ask(Component parent, String title, String... labels) {
        // label and the textbox
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));

        JTextField[] fields = new JTextField[labels.length];

        for (int i = 0; i < labels.length; i++) {
            panel.add(new JLabel(labels[i]));

            fields[i] = new JTextField(15);
            panel.add(fields[i]);
        }

        if (JOptionPane.showConfirmDialog(parent, panel, title, JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION)
            return null;
        String[] values = new String[labels.length];

        for (int i = 0; i < values.length; i++) values[i] = fields[i].getText().trim();
        return values;
    }
    // error handling for the data and shows invalid if not a date
    public static LocalDate parseDate(Component parent, String text) {
        try {
            return LocalDate.parse(text);
        } catch (DateTimeParseException e) {
            showError(parent, "This is the allowed format : YYYY-MM-DD, e.g. 2022-11-09");
            return null;
        }
    }
    // the show error method
    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "An error has occurred!", JOptionPane.ERROR_MESSAGE);
    }
}
