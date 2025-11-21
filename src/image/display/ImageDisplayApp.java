package image.display;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class ImageDisplayApp extends JFrame {
    private String imagePath;

    public ImageDisplayApp(String imagePath) {
        this.imagePath = imagePath;
        setTitle("Image Display");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        File imageFile = new File(imagePath);
        if (imageFile.exists()) {
            Image image = Toolkit.getDefaultToolkit().getImage(imagePath);
            g.drawImage(image, 50, 50, 500, 300, this);
        } else {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 16));
            g.drawString("Image not found: " + imagePath, 50, 100);
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide image path as command line argument");
            return;
        }

        String imagePath = args[0];
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ImageDisplayApp(imagePath).setVisible(true);
            }
        });
    }
}