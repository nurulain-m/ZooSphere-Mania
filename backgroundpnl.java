import javax.swing.*;
import java.awt.*;

public class backgroundpnl extends JPanel {
    private Image backgroundImage;
    private float opacity = 0.5f; // 0.0 = fully transparent, 1.0 = fully opaque

    public backgroundpnl(String imagePath) {
        backgroundImage = new ImageIcon(imagePath).getImage();
    }

    public void setOpacity(float opacity) {
        this.opacity = Math.max(0.2f, Math.min(1.0f, opacity)); // clamp between 0 and 1
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            Graphics2D g2d = (Graphics2D) g.create();
            // Apply transparency
            g2d.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, opacity));
            g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
            g2d.dispose();
        }
    }
}
