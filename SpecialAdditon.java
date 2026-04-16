import java.awt.*;
import javax.swing.*;

public class SpecialAdditon extends JPanel {

    private JRadioButton sight;
    private JRadioButton feed;
    private JRadioButton animal_care;
    private ButtonGroup bg;

    public SpecialAdditon() {
         
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));
 

        setLayout(new GridLayout(3, 1, 10, 10));
        setPreferredSize(new Dimension(250, 240));
        setBorder(BorderFactory.createTitledBorder("Special Addition"));

        // Radio buttons
        sight = new JRadioButton("Sightseeing");
        feed = new JRadioButton("Feeding", true);
        animal_care = new JRadioButton("Animal care (incl. Feeding) ");
        

        // Group
        bg = new ButtonGroup();
        bg.add(sight);
        bg.add(feed);
        bg.add(animal_care);

        // Add packages
        add(createPackagePanel(sight, "Free"));
        add(createPackagePanel(feed, "RM 5.00"));
        add(createPackagePanel(animal_care, "RM 10.00"));
    }

    private JPanel createPackagePanel(JRadioButton radio, String price) {

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        radio.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel priceLabel = new JLabel(price);
        priceLabel.setForeground(Color.GRAY);
        priceLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(radio);
        panel.add(Box.createVerticalStrut(3));
        panel.add(priceLabel);

        return panel;
    }

    public int getSelectedAdditionIndex() {
        if (sight.isSelected())
            return 0;
        else if (feed.isSelected())
            return 1;
        else
            return 2;
    }

    public String getAdditionName() {
        if (sight.isSelected())
            return "Sightseeing";
        else if (feed.isSelected())
            return "Feeding";
        else
            return "Animal care";
    }
}
