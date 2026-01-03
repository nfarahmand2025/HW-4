import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Locale;

public class Calculator implements ActionListener {

    JFrame frame;
    JTextField screen;

    double num1 = 0, num2 = 0, result = 0;
    char operator = ' ';
    boolean isOperatorClicked = false;
    boolean isResultDisplayed = false;

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        SwingUtilities.invokeLater(() -> new Calculator());
    }

    public Calculator() {
        prepareFrame();
        addScreen();
        addButtons();
        frame.setVisible(true);
    }

    private void prepareFrame() {
        frame = new JFrame("ماشین حساب");
        frame.setSize(350, 480);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));
        ((JPanel) frame.getContentPane()).setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    private void addScreen() {
        screen = new JTextField("");
        screen.setFont(new Font("Arial", Font.BOLD, 32));
        screen.setHorizontalAlignment(JTextField.RIGHT);
        screen.setEditable(false);
        screen.setBackground(Color.WHITE);
        screen.setPreferredSize(new Dimension(300, 60));
        frame.add(screen, BorderLayout.NORTH);
    }

    private void addButtons() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));

        JPanel numberPanel = new JPanel(new GridLayout(4, 3, 8, 8));
        String[] numButtons = {"7", "8", "9", "4", "5", "6", "1", "2", "3", ".", "0", "="};

        for (String label : numButtons) {
            JButton btn = new JButton(label);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
            btn.setFocusable(false);
            btn.addActionListener(this);
            if (label.equals("=")) btn.setForeground(Color.BLUE);
            numberPanel.add(btn);
        }


        JPanel opPanel = new JPanel(new GridLayout(5, 1, 8, 8));
        String[] ops = {"C", "/", "*", "-", "+"};

        for (String label : ops) {
            JButton btn = new JButton(label);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
            btn.setFocusable(false);
            btn.addActionListener(this);
            if (label.equals("C")) {
                btn.setForeground(Color.BLUE);
            } else {
                btn.setForeground(Color.RED);
            }
            opPanel.add(btn);
        }

        mainPanel.add(numberPanel, BorderLayout.CENTER);
        mainPanel.add(opPanel, BorderLayout.EAST);
        frame.add(mainPanel, BorderLayout.CENTER);
    }

    private String formatNumber(double d) {
        if (d == (long) d) {
            return String.format("%d", (long) d);
        } else {
            return String.format("%s", d);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.equals("C")) {
            screen.setText("");
            num1 = 0; num2 = 0;
            operator = ' ';
            isOperatorClicked = false;
            isResultDisplayed = false;
        }

        else if (cmd.equals("=")) {
            if (isOperatorClicked) {
                String[] parts = screen.getText().split(" ");
                if (parts.length == 3) {
                    try {
                        num1 = Double.parseDouble(parts[0]);
                        num2 = Double.parseDouble(parts[2]);

                        switch (operator) {
                            case '+': result = num1 + num2;
                            break;
                            case '-': result = num1 - num2;
                            break;
                            case '*': result = num1 * num2;
                            break;
                            case '/':
                                if (num2 == 0) { screen.setText("Error"); return; }
                                result = num1 / num2;
                                break;
                        }
                        screen.setText(formatNumber(result));
                        isOperatorClicked = false;
                        isResultDisplayed = true;
                    } catch (Exception ex) {
                        screen.setText("Error");
                    }
                }
            }
        }

        else if ("+-*/".contains(cmd)) {

            if (screen.getText().isEmpty()) {
                if (cmd.equals("-")) {
                    screen.setText("-");
                }
                return;
            }

            if (isOperatorClicked) return;

            operator = cmd.charAt(0);
            isOperatorClicked = true;
            isResultDisplayed = false;
            screen.setText(screen.getText() + " " + operator + " ");
        }

        else {
            if (isResultDisplayed) {
                screen.setText("");
                isResultDisplayed = false;
            }

            if (cmd.equals(".")) {
                String currentText = screen.getText();
                if (isOperatorClicked) {
                    String[] parts = currentText.split(" ");
                    if (parts.length < 3 || !parts[parts.length-1].contains(".")) {
                        screen.setText(currentText + cmd);
                    }
                } else {
                    if (!currentText.contains(".")) {
                        screen.setText(currentText + cmd);
                    }
                }
            } else {
                screen.setText(screen.getText() + cmd);
            }
        }
    }
}