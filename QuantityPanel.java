import java.awt.*;
import javax.swing.*;

public class QuantityPanel extends JPanel {

    private JCheckBox adult;
    private JCheckBox senior;
    private JCheckBox kids;
    private JCheckBox foreigner;

    private JSpinner qtyAdult;
    private JSpinner qtySenior;
    private JSpinner qtyKids;
    private JSpinner qtyForeigner;

    public QuantityPanel() {

        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));

        // 8 rows, 2 columns
        setLayout(new GridLayout(8, 2, 10, 5));
        setBorder(BorderFactory.createTitledBorder("Quantity"));

        // Checkboxes
        adult = new JCheckBox("Adult");
        senior = new JCheckBox("Senior Citizen");
        kids = new JCheckBox("Kids");
        foreigner = new JCheckBox("Foreigner");

        // Transparent checkboxes
       adult.setOpaque(false);
       senior.setOpaque(false);
       kids.setOpaque(false);
       foreigner.setOpaque(false);

        // Spinners
        qtyAdult = new JSpinner(new SpinnerNumberModel(0, 0, 20, 1));
        qtySenior = new JSpinner(new SpinnerNumberModel(0, 0, 20, 1));
        qtyKids = new JSpinner(new SpinnerNumberModel(0, 0, 20, 1));
        qtyForeigner = new JSpinner(new SpinnerNumberModel(0, 0, 20, 1));

        // Disable initially
        qtyAdult.setEnabled(false);
        qtySenior.setEnabled(false);
        qtyKids.setEnabled(false);
        qtyForeigner.setEnabled(false);

        // Actions
        adult.addActionListener(e -> toggleSpinner(adult, qtyAdult));
        senior.addActionListener(e -> toggleSpinner(senior, qtySenior));
        kids.addActionListener(e -> toggleSpinner(kids, qtyKids));
        foreigner.addActionListener(e -> toggleSpinner(foreigner, qtyForeigner));

        // ===== ADULT =====
        add(adult);
        add(qtyAdult);
        add(new JLabel("RM 10.00 x 1"));
        add(new JLabel(""));

        // ===== SENIOR =====
        add(senior);
        add(qtySenior);
        add(new JLabel("RM 5.00 x 1"));
        add(new JLabel(""));

        // ===== KIDS =====
        add(kids);
        add(qtyKids);
        add(new JLabel("RM 2.00 x 1"));
        add(new JLabel(""));

        // ===== FOREIGNER =====
        add(foreigner);
        add(qtyForeigner);
        add(new JLabel("RM 20.00 x 1"));
        add(new JLabel(""));
    }

    private void toggleSpinner(JCheckBox box, JSpinner spinner) {
        spinner.setEnabled(box.isSelected());
        if (!box.isSelected())
            spinner.setValue(0);
    }

    // Get quantities
    public int getAdultQty() {
        return (int) qtyAdult.getValue();
    }

    public int getSeniorQty() {
        return (int) qtySenior.getValue();
    }

    public int getKidsQty() {
        return (int) qtyKids.getValue();
    }

    public int getForeignerQty() {
        return (int) qtyForeigner.getValue();
    }
}