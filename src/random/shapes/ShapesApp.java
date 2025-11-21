package random.shapes;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class ShapesApp extends JFrame {
    private random.shapes.Shape[] shapes;
    private Random random;

    public ShapesApp() {
        setTitle("Random Shapes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        random = new Random();
        shapes = new random.shapes.Shape[20];
        generateShapes();
    }

    private void generateShapes() {
        for (int i = 0; i < shapes.length; i++) {
            Color color = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
            int x = random.nextInt(700);
            int y = random.nextInt(500);

            if (random.nextBoolean()) {
                // Создаем круг
                int radius = 20 + random.nextInt(50);
                shapes[i] = new Circle(color, x, y, radius);
            } else {
                // Создаем прямоугольник
                int width = 30 + random.nextInt(100);
                int height = 30 + random.nextInt(100);
                shapes[i] = new Rectangle(color, x, y, width, height);
            }
        }
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        for (Shape shape : shapes) {
            if (shape != null) {
                shape.draw(g);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new ShapesApp().setVisible(true);
            }
        });
    }
}