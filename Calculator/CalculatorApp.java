import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class CalculatorApp extends JFrame implements ActionListener {

    private JTextField displayField;
    private JTextArea historyArea;
    private String currentInput = "";
    private double num1 = 0, num2 = 0, result = 0;
    private char operator;
    private ArrayList<String> historyList = new ArrayList<>();

    public CalculatorApp() {
        setTitle("Calculator App with History");
        setSize(350, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));
        setLocationRelativeTo(null);

        // Display field
        displayField = new JTextField();
        displayField.setFont(new Font("Arial", Font.BOLD, 30));
        displayField.setHorizontalAlignment(SwingConstants.RIGHT);
        displayField.setEditable(false);
        add(displayField, BorderLayout.NORTH);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", "C", "=", "+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 20));
            btn.addActionListener(this);
            buttonPanel.add(btn);
        }

        add(buttonPanel, BorderLayout.CENTER);

        // History section
        JPanel historyPanel = new JPanel(new BorderLayout());
        historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 14));
        JScrollPane scrollPane = new JScrollPane(historyArea);

        JButton clearHistoryBtn = new JButton("Clear History");
        clearHistoryBtn.addActionListener(e -> {
            historyList.clear();
            historyArea.setText("");
        });

        historyPanel.add(new JLabel("History"), BorderLayout.NORTH);
        historyPanel.add(scrollPane, BorderLayout.CENTER);
        historyPanel.add(clearHistoryBtn, BorderLayout.SOUTH);

        add(historyPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.charAt(0) >= '0' && cmd.charAt(0) <= '9') {
            currentInput += cmd;
            displayField.setText(currentInput);
        } else if (cmd == "C") {
            currentInput = "";
            displayField.setText("");
        } else if (cmd == "=") {
            num2 = Double.parseDouble(currentInput);
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': 
                    if (num2 == 0) {
                        displayField.setText("Error");
                        return;
                    }
                    result = num1 / num2; 
                    break;
            }
            displayField.setText(String.valueOf(result));

            // Save to history
            String record = num1 + " " + operator + " " + num2 + " = " + result;
            historyList.add(record);
            updateHistory();

            currentInput = String.valueOf(result);
        } else { 
            if (!currentInput.isEmpty()) {
                num1 = Double.parseDouble(currentInput);
                operator = cmd.charAt(0);
                currentInput = "";
            }
        }
    }

    private void updateHistory() {
        StringBuilder sb = new StringBuilder();
        for (String record : historyList) {
            sb.append(record).append("\n");
        }
        historyArea.setText(sb.toString());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new CalculatorApp().setVisible(true);
        });
    }
}
