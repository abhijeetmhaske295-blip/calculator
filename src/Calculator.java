import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {
    int borderWidth = 360;
    int borderHeight = 540;
    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(88, 88, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);
    String[] buttonText = {
            "AC", "+/-", "%", "/",
            "7", "8", "9", "X",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ".", "√", "="
    };
    String[] rightSymbols = {"+", "-", "X", "/", "="};
    String[] topSymbols = {"AC", "+/-", "%"};
    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonPanel = new JPanel();
    double firstNumber = 0;
    String operator = "";
    boolean startNewNumber = false;
    Calculator() {
        frame.setSize(borderWidth, borderHeight);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.white);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 60));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);
        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);
        buttonPanel.setLayout(new GridLayout(5, 4));
        buttonPanel.setBackground(customBlack);
        frame.add(buttonPanel, BorderLayout.CENTER);
        for (int i = 0; i < buttonText.length; i++) {
            JButton button = new JButton(buttonText[i]);
            button.setFont(new Font("Arial", Font.PLAIN, 30));
            button.setFocusable(false);
            button.setBorder(new LineBorder(customBlack));
            String buttonValue = buttonText[i];
            if (Arrays.asList(topSymbols).contains(buttonValue)) {
                button.setBackground(customLightGray);
                button.setForeground(customBlack);
            }
            else if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                button.setBackground(customOrange);
                button.setForeground(Color.white);
            }
            else {
                button.setBackground(customDarkGray);
                button.setForeground(Color.white);
            }
            buttonPanel.add(button);
            button.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    JButton button = (JButton) e.getSource();
                    String buttonValue = button.getText();
                    if (Arrays.asList(rightSymbols).contains(buttonValue)) {
                        if (buttonValue.equals("=")) {
                            if (operator.isEmpty()) {
                                return;
                            }
                            double secondNumber;
                            try {
                                secondNumber =
                                        Double.parseDouble(displayLabel.getText());
                            } catch (Exception ex) {
                                displayLabel.setText("Error");
                                return;
                            }
                            double result = 0;
                            switch (operator) {
                                case "+":
                                    result = firstNumber + secondNumber;
                                    break;
                                case "-":
                                    result = firstNumber - secondNumber;
                                    break;
                                case "X":
                                    result = firstNumber * secondNumber;
                                    break;
                                case "/":
                                    if (secondNumber == 0) {
                                        displayLabel.setText("Error");
                                        operator = "";
                                        return;
                                    }
                                    result = firstNumber / secondNumber;
                                    break;
                            }
                            displayLabel.setText(removeDecimal(result));
                            firstNumber = result;
                            operator = "";
                            startNewNumber = true;
                        }
                        else {
                            try {
                                firstNumber =
                                        Double.parseDouble(displayLabel.getText());
                            } catch (Exception ex) {
                                displayLabel.setText("Error");
                                return;
                            }
                            operator = buttonValue;
                            startNewNumber = true;
                        }
                    }
                    else if (Arrays.asList(topSymbols).contains(buttonValue)) {
                        if (buttonValue.equals("AC")) {
                            displayLabel.setText("0");
                            firstNumber = 0;
                            operator = "";
                            startNewNumber = false;
                        }
                        else if (buttonValue.equals("+/-")) {
                            if (!displayLabel.getText().equals("0")
                                    && !displayLabel.getText().equals("Error")) {
                                if (displayLabel.getText().contains("-")) {
                                    displayLabel.setText(
                                            displayLabel.getText().substring(1)
                                    );
                                } else {
                                    displayLabel.setText(
                                            "-" + displayLabel.getText()
                                    );
                                }
                            }
                        }
                        else if (buttonValue.equals("%")) {
                            try {
                                double value =
                                        Double.parseDouble(displayLabel.getText());
                                value = value / 100;
                                displayLabel.setText(
                                        removeDecimal(value)
                                );
                            } catch (Exception ex) {
                                displayLabel.setText("Error");
                            }
                        }
                    }
                    else if (buttonValue.equals("√")) {
                        try {
                            double value =
                                    Double.parseDouble(displayLabel.getText());
                            if (value < 0) {
                                displayLabel.setText("Error");
                            } else {
                                double result = Math.sqrt(value);
                                displayLabel.setText(
                                        removeDecimal(result)
                                );
                            }
                        } catch (Exception ex) {
                            displayLabel.setText("Error");
                        }
                    }
                    else if (buttonValue.equals(".")) {
                        if (startNewNumber) {
                            displayLabel.setText("0.");
                            startNewNumber = false;
                        } else if (!displayLabel.getText().contains(".")) {
                            displayLabel.setText(
                                    displayLabel.getText() + "."
                            );
                        }
                    }
                    else if ("0123456789".contains(buttonValue)) {
                        if (displayLabel.getText().equals("Error")) {
                            displayLabel.setText(buttonValue);
                            startNewNumber = false;
                        } else if (startNewNumber) {
                            displayLabel.setText(buttonValue);
                            startNewNumber = false;
                        } else if (displayLabel.getText().equals("0")) {
                            displayLabel.setText(buttonValue);
                        } else {
                            displayLabel.setText(
                                    displayLabel.getText() + buttonValue
                            );
                        }
                    }
                }
            });
        }
        frame.setVisible(true);
    }
    String removeDecimal(double value) {
        if (value == (long) value) {
            return String.format("%d", (long) value);
        }
        return String.valueOf(value);
    }
    public static void main(String[] args) {
        new Calculator();
    }
}