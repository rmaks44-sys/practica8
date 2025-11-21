package animation.frames;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class AnimationApp extends JFrame {
    private static final int FRAME_COUNT = 4; // Количество кадров в анимации
    private int currentFrame = 0;
    private Timer timer;

    public AnimationApp() {
        setTitle("Animation");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 400);
        setLocationRelativeTo(null);

        startAnimation();
    }

    private void startAnimation() {
        // Таймер для смены кадров (каждые 500 мс)
        timer = new Timer(500, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                currentFrame = (currentFrame + 1) % FRAME_COUNT;
                repaint();
            }
        });
        timer.start();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);

        // В реальном приложении здесь бы загружались разные изображения
        // Для демонстрации рисуем простые фигуры, которые меняются

        g.setColor(getFrameColor(currentFrame));

        switch (currentFrame) {
            case 0:
                // Первый кадр - круг
                g.fillOval(100, 100, 200, 200);
                break;
            case 1:
                // Второй кадр - квадрат
                g.fillRect(100, 100, 200, 200);
                break;
            case 2:
                // Третий кадр - треугольник
                int[] xPoints = {200, 100, 300};
                int[] yPoints = {100, 300, 300};
                g.fillPolygon(xPoints, yPoints, 3);
                break;
            case 3:
                // Четвертый кадр - звезда
                drawStar(g, 200, 200, 100, 50, 5);
                break;
        }

        // Отображаем номер текущего кадра
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Frame: " + (currentFrame + 1), 10, 30);
    }

    private Color getFrameColor(int frame) {
        switch (frame) {
            case 0: return Color.RED;
            case 1: return Color.BLUE;
            case 2: return Color.GREEN;
            case 3: return Color.ORANGE;
            default: return Color.BLACK;
        }
    }

    private void drawStar(Graphics g, int centerX, int centerY, int outerRadius, int innerRadius, int points) {
        int[] xPoints = new int[points * 2];
        int[] yPoints = new int[points * 2];

        for (int i = 0; i < points * 2; i++) {
            double angle = Math.PI * i / points;
            int radius = (i % 2 == 0) ? outerRadius : innerRadius;
            xPoints[i] = centerX + (int) (radius * Math.cos(angle));
            yPoints[i] = centerY + (int) (radius * Math.sin(angle));
        }

        g.fillPolygon(xPoints, yPoints, points * 2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new AnimationApp().setVisible(true);
            }
        });
    }
}