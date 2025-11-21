package football.match;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MatchResultApp extends JFrame {
    private int milanScore = 0;
    private int madridScore = 0;
    private JLabel resultLabel;
    private JLabel lastScorerLabel;
    private JLabel winnerLabel;

    public MatchResultApp() {
        setTitle("Football Match Results");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 200);
        setLocationRelativeTo(null);

        initComponents();
    }

    private void initComponents() {
        setLayout(new GridLayout(3, 1));

        // Панель для кнопок
        JPanel buttonPanel = new JPanel(new FlowLayout());
        JButton milanButton = new JButton("AC Milan");
        JButton madridButton = new JButton("Real Madrid");

        buttonPanel.add(milanButton);
        buttonPanel.add(madridButton);

        // Панель для результатов
        JPanel resultPanel = new JPanel(new FlowLayout());
        resultLabel = new JLabel("Result: 0 X 0");
        resultLabel.setFont(new Font("Arial", Font.BOLD, 16));
        resultPanel.add(resultLabel);

        // Панель для дополнительной информации
        JPanel infoPanel = new JPanel(new GridLayout(2, 1));
        lastScorerLabel = new JLabel("Last Scorer: N/A");
        winnerLabel = new JLabel("Winner: DRAW");

        infoPanel.add(lastScorerLabel);
        infoPanel.add(winnerLabel);

        // Добавляем все панели на форму
        add(buttonPanel);
        add(resultPanel);
        add(infoPanel);

        // Обработчики событий для кнопок
        milanButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                milanScore++;
                updateResults("AC Milan");
            }
        });

        madridButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                madridScore++;
                updateResults("Real Madrid");
            }
        });
    }

    private void updateResults(String lastScorer) {
        resultLabel.setText("Result: " + milanScore + " X " + madridScore);
        lastScorerLabel.setText("Last Scorer: " + lastScorer);

        if (milanScore > madridScore) {
            winnerLabel.setText("Winner: AC Milan");
        } else if (madridScore > milanScore) {
            winnerLabel.setText("Winner: Real Madrid");
        } else {
            winnerLabel.setText("Winner: DRAW");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MatchResultApp().setVisible(true);
            }
        });
    }
}