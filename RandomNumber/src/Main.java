import javax.swing.*;
import java.awt.*;

void main() {
    SwingUtilities.invokeLater(() -> {
        JFrame frame = new JFrame("Генератор случайных чисел");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 100);
        frame.setLayout(new FlowLayout());

        JLabel label = new JLabel("Случайное число: ");
        label.setFont(new Font("Arial", Font.BOLD, 16));

        JButton button = new JButton("Generate");
        button.setFont(new Font("Arial", Font.PLAIN, 14));

        button.addActionListener(e -> {
            Random random = new Random();
            int randomNumber = random.nextInt(100) + 1;
            label.setText("Случайное число: " + randomNumber);
        });

        frame.add(button);
        frame.add(label);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    });
}
