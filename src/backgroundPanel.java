import javax.swing.*;
import java.awt.*;

public class backgroundPanel extends JPanel {
    private Image backgroundImage;

    public backgroundPanel(String imagePath) {
        java.net.URL imgURL = getClass().getResource(imagePath);
        if (imgURL != null) {
            backgroundImage = new ImageIcon(imgURL).getImage();
            System.out.println("✅ Loaded background: " + imgURL);
        } else {
            System.err.println("⚠️ Could not find image: " + imagePath);
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (backgroundImage != null) {
            g.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        }
    }
}
