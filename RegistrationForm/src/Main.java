import javax.swing.*;
import java.awt.*;

void main() {
    SwingUtilities.invokeLater(() -> {
        JFrame frame = new JFrame("Форма регистрации");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 10, 20));

        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();

        inputPanel.add(new JLabel("Имя:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Возраст:"));
        inputPanel.add(ageField);

        JPanel buttonPanel = new JPanel();
        JButton submitButton = new JButton("Submit");
        buttonPanel.add(submitButton);

        JPanel resultPanel = new JPanel();
        JLabel resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        resultPanel.add(resultLabel);

        frame.add(inputPanel, BorderLayout.NORTH);
        frame.add(buttonPanel, BorderLayout.CENTER);
        frame.add(resultPanel, BorderLayout.SOUTH);

        submitButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String ageText = ageField.getText().trim();

            if (name.isEmpty()) {
                resultLabel.setForeground(Color.RED);
                resultLabel.setText("Ошибка: Имя не может быть пустым");
                return;
            }

            if (ageText.isEmpty()) {
                resultLabel.setForeground(Color.RED);
                resultLabel.setText("Ошибка: Возраст не может быть пустым");
                return;
            }

            boolean hasNonDigit = false;
            for (int i = 0; i < ageText.length(); i++) {
                char c = ageText.charAt(i);
                if (c < '0' || c > '9') {
                    hasNonDigit = true;
                    break;
                }
            }

            if (hasNonDigit) {
                resultLabel.setForeground(Color.RED);
                resultLabel.setText("Ошибка: Возраст должен содержать только цифры");
                return;
            }

            int age = Integer.parseInt(ageText);

            if (age < 0) {
                resultLabel.setForeground(Color.RED);
                resultLabel.setText("Ошибка: Возраст не может быть отрицательным");
                return;
            }

            if (age > 150) {
                resultLabel.setForeground(Color.RED);
                resultLabel.setText("Ошибка: Возраст должен быть меньше 150 лет");
                return;
            }

            resultLabel.setForeground(Color.GREEN);
            resultLabel.setText("Пользователь: " + name + ", возраст: " + age);
        });

        frame.setSize(400, 200);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    });
}