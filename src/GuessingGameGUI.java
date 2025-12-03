import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class GuessingGameGUI extends JFrame {

    private int target;
    private int attempts;
    private JTextField inputField;
    private JLabel messageLabel;

    public GuessingGameGUI() {
        setTitle("Number Guessing Game");
        setSize(400, 250);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        Random random = new Random();
        target = random.nextInt(100) + 1;
        attempts = 0;

        add(new JLabel("Enter number between 1–100:"));

        inputField = new JTextField(10);
        add(inputField);

        JButton guessBtn = new JButton("Guess");
        add(guessBtn);

        messageLabel = new JLabel("");
        add(messageLabel);

        guessBtn.addActionListener(e -> {
            int guess = Integer.parseInt(inputField.getText());
            attempts++;

            if (guess == target) {
                messageLabel.setText("Correct! Attempts: " + attempts);
            } else if (guess > target) {
                messageLabel.setText("Too High!");
            } else {
                messageLabel.setText("Too Low!");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new GuessingGameGUI();
    }
}

