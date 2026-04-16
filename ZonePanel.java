import java.awt.*;
import javax.swing.*;

public class ZonePanel extends JPanel {

    private JRadioButton Reptilia;
    private JRadioButton Bird;
    private JRadioButton Safari;
    private JRadioButton PackageA;
    private JRadioButton PackageB;
    private ButtonGroup bg;

    public ZonePanel() {

        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));


        setLayout(new GridLayout(5, 1, 10, 10));
        setBorder(BorderFactory.createTitledBorder("Zone"));

        // ===== Load images =====
        ImageIcon reptIcon = new ImageIcon(
                new ImageIcon(getClass().getResource("/images/Reptilia.jpg"))
                        .getImage().getScaledInstance(80, 60, Image.SCALE_SMOOTH));

        ImageIcon birdIcon = new ImageIcon(
                new ImageIcon(getClass().getResource("/images/Bird.jpg"))
                        .getImage().getScaledInstance(80, 60, Image.SCALE_SMOOTH));

        ImageIcon safariIcon = new ImageIcon(
                new ImageIcon(getClass().getResource("/images/Safari.jpg"))
                        .getImage().getScaledInstance(80, 60, Image.SCALE_SMOOTH));

        ImageIcon packageAIcon = new ImageIcon(
                new ImageIcon(getClass().getResource("/images/Package A.jpg"))
                        .getImage().getScaledInstance(80, 60, Image.SCALE_SMOOTH));

        ImageIcon packageBIcon = new ImageIcon(
                new ImageIcon(getClass().getResource("/images/Package B.jpg"))
                        .getImage().getScaledInstance(80, 60, Image.SCALE_SMOOTH));

        // ===== Radio buttons =====
        Reptilia = new JRadioButton("Reptilia", true);
        Bird = new JRadioButton("Bird");
        Safari = new JRadioButton("Safari");
        PackageA = new JRadioButton("Package A (Any 2 Zones)");
        PackageB = new JRadioButton("Package B (All Zones)"); // fixed to match price

        bg = new ButtonGroup();
        bg.add(Reptilia);
        bg.add(Bird);
        bg.add(Safari);
        bg.add(PackageA);
        bg.add(PackageB);

        // ===== Add zones =====
        add(createZonePanel(reptIcon, Reptilia, "RM 15.00"));
        add(createZonePanel(birdIcon, Bird, "RM 15.00"));
        add(createZonePanel(safariIcon, Safari, "RM 15.00"));

        // ===== Add packages =====
        add(createZonePanel(packageAIcon, PackageA, "RM 25.00"));
        add(createZonePanel(packageBIcon, PackageB, "RM 30.00"));
    }

    private JPanel createZonePanel(ImageIcon icon, JRadioButton radio, String price) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        if (icon != null) {
            JLabel imageLabel = new JLabel(icon);
            imageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(imageLabel);
            panel.add(Box.createVerticalStrut(5));
        }

        radio.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(radio);

        if (!price.isEmpty()) {
            JLabel priceLabel = new JLabel(price);
            priceLabel.setForeground(Color.GRAY);
            priceLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            panel.add(priceLabel);
        }

        return panel;
    }

    public String getZoneName() {
        if (Reptilia.isSelected()) return "Reptilia";
        else if (Bird.isSelected()) return "Bird";
        else if (Safari.isSelected()) return "Safari";
        else if (PackageA.isSelected()) return "Package A (Any 2 Zones)";
        else return "Package B (All Zones)";
    }

    public int getSelectedZoneIndex() {
        if (Reptilia.isSelected() || Bird.isSelected() || Safari.isSelected()) return 0;
        else if (PackageA.isSelected()) return 1;
        else return 2; // Package B
    }
}
