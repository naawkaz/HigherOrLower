package com.mycompany.simple;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Collections;

public class HigherOrLower extends JFrame {

    private ArrayList<Card> deck;
    private Card currentCard, nextCard;
    private int score;
    private JLabel currentCardLabel, nextCardLabel, scoreLabel;
    private JButton higherButton, lowerButton;

    public HigherOrLower() {
        initUI();
        startNewGame();
    }

    private void initUI() {
        setTitle("Higher or Lower");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Center: Cards
        JPanel cardPanel = new JPanel(new GridLayout(1, 2, 30, 0));
        cardPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));
        cardPanel.setBackground(new Color(0, 100, 0));

        currentCardLabel = createCardLabel();
        nextCardLabel = createCardLabel();
        cardPanel.add(currentCardLabel);
        cardPanel.add(nextCardLabel);

        // South: Bottom Bar
        JPanel bottomBar = new JPanel(new GridBagLayout());
        bottomBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Color.GRAY));
        GridBagConstraints gbc = new GridBagConstraints();

        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 22));
        scoreLabel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        gbc.gridx = 0;
        bottomBar.add(scoreLabel, gbc);

        JPanel line = new JPanel() {
            {
                setPreferredSize(new Dimension(2, 40));
                setBackground(Color.GRAY);
            }
        };
        gbc.gridx = 1;
        gbc.insets = new Insets(0, 10, 0, 10);
        bottomBar.add(line, gbc);

        JPanel ctrl = new JPanel(new BorderLayout());
        JLabel instr = new JLabel("Is the face down card:", 0);
        instr.setFont(new Font("Arial", Font.ITALIC, 13));

        JPanel btnPnl = new JPanel(new FlowLayout(1, 10, 5));
        higherButton = new JButton("Higher");
        lowerButton = new JButton("Lower");
        higherButton.addActionListener(e -> eval(true));
        lowerButton.addActionListener(e -> eval(false));
        btnPnl.add(higherButton);
        btnPnl.add(new JLabel("or"));
        btnPnl.add(lowerButton);

        ctrl.add(instr, "North");
        ctrl.add(btnPnl, "Center");
        gbc.gridx = 2;
        gbc.weightx = 1.0;
        bottomBar.add(ctrl, gbc);

        add(cardPanel, "Center");
        add(bottomBar, "South");
        setSize(550, 420); // Shorter frame height
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JLabel createCardLabel() {
        JLabel l = new JLabel("", 0);
        l.setFont(new Font("Monospaced", Font.BOLD, 16));
        l.setOpaque(true);
        l.setBackground(Color.WHITE);
        l.setBorder(BorderFactory.createLineBorder(Color.BLACK, 2));
        // Aspect Ratio 5:7 (e.g., 150 width / 210 height)
        l.setPreferredSize(new Dimension(150, 210));
        return l;
    }

    private void startNewGame() {
        deck = new ArrayList<>();
        String[] s = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] r = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King", "Ace"};
        for (String suit : s) {
            for (int i = 0; i < r.length; i++) {
                deck.add(new Card(r[i], suit, i + 2));
            }
        }
        Collections.shuffle(deck);
        currentCard = deck.remove(0);
        nextCard = deck.remove(0);
        score = 0;
        updateUI();
    }

    private void updateUI() {
        currentCardLabel.setText(currentCard.toString());
        nextCardLabel.setText("<html><center>???<br>Down</center></html>");
        scoreLabel.setText("Score: " + score);
    }

    private void eval(boolean high) {
        if (high ? (nextCard.value >= currentCard.value) : (nextCard.value <= currentCard.value)) {
            score++;
            currentCard = nextCard;
            if (deck.isEmpty()) {
                end("Perfect!");
            } else {
                nextCard = deck.remove(0);
                updateUI();
            }
        } else {
            nextCardLabel.setText(nextCard.toString());
            end("WRONG! \nScore: " + score);
        }
    }

    private void end(String m) {
        JOptionPane.showOptionDialog(this, m, "Game Over", 0, 1, null, new Object[]{"Restart"}, "Restart");
        startNewGame();
    }

    record Card(String rank, String suit, int value) {

        public String toString() {
            return "<html><center>" + rank + "<br>of<br>" + suit + "</center></html>";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(HigherOrLower::new);
    }
}
