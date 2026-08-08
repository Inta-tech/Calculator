import javax.swing.*;
import java.awt.*;

public class Iphone extends JFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator");
        frame.setLayout(null);

        JTextField display = new JTextField();
        display.setBounds(10, 20, 300, 60);
        display.setFont(new Font("Segoe UI", Font.BOLD, 28));
        display.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(display);

        // Variables for storing values
        final double[] num1 = {0};
        final double[] num2 = {0};
        final String[] operator = {""};

        // Row 1
        JButton bt1 = new JButton("⌫");
        bt1.setBounds(10, 100, 70, 60);
        frame.add(bt1);

        JButton bt2 = new JButton("AC");
        bt2.setBounds(90, 100, 70, 60);
        frame.add(bt2);

        JButton bt20 = new JButton("±");
        bt20.setBounds(170, 100, 70, 60);
        frame.add(bt20);

        JButton bt3 = new JButton("%");
        bt3.setBounds(250, 100, 60, 60);
        bt3.setFont(new Font("Segoe UI", Font.BOLD, 18));
        frame.add(bt3);

        // Row 2
        JButton bt5 = new JButton("7");
        bt5.setBounds(10, 170, 70, 60);
        frame.add(bt5);

        JButton bt6 = new JButton("8");
        bt6.setBounds(90, 170, 70, 60);
        frame.add(bt6);

        JButton bt7 = new JButton("9");
        bt7.setBounds(170, 170, 70, 60);
        frame.add(bt7);

        JButton bt4 = new JButton("/");
        bt4.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bt4.setBounds(250, 170, 60, 60);
        frame.add(bt4);

        // Row 3
        JButton bt9 = new JButton("4");
        bt9.setBounds(10, 240, 70, 60);
        frame.add(bt9);

        JButton bt10 = new JButton("5");
        bt10.setBounds(90, 240, 70, 60);
        frame.add(bt10);

        JButton bt11 = new JButton("6");
        bt11.setBounds(170, 240, 70, 60);
        frame.add(bt11);

        JButton bt8 = new JButton("*");
        bt8.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bt8.setBounds(250, 240, 60, 60);
        frame.add(bt8);

        // Row 4
        JButton bt13 = new JButton("1");
        bt13.setBounds(10, 310, 70, 60);
        frame.add(bt13);

        JButton bt14 = new JButton("2");
        bt14.setBounds(90, 310, 70, 60);
        frame.add(bt14);

        JButton bt15 = new JButton("3");
        bt15.setBounds(170, 310, 70, 60);
        frame.add(bt15);

        JButton bt12 = new JButton("-");
        bt12.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bt12.setBounds(250, 310, 60, 60);
        frame.add(bt12);

        // Row 5
        JButton bt17 = new JButton("0");
        bt17.setBounds(10, 380, 150, 60);
        frame.add(bt17);

        JButton bt18 = new JButton(".");
        bt18.setBounds(170, 380, 70, 60);
        bt18.setFont(new Font("Segoe UI", Font.BOLD, 20));
        frame.add(bt18);

        JButton bt16 = new JButton("+");
        bt16.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bt16.setBounds(250, 380, 60, 60);
        frame.add(bt16);

        // Row 6
        JButton bt19 = new JButton("=");
        bt19.setBounds(10, 450, 300, 60);
        bt19.setFont(new Font("Segoe UI", Font.BOLD, 24));
        frame.add(bt19);

        JButton bt21 = new JButton("√");
        bt21.setBounds(250, 100, 60, 60);
        frame.add(bt21);

        // ---------- Button Functions ----------
        JButton[] numButtons = {bt5, bt6, bt7, bt9, bt10, bt11, bt13, bt14, bt15, bt17};
        for (JButton b : numButtons)
            b.addActionListener(e -> display.setText(display.getText() + b.getText()));

        bt18.addActionListener(e -> display.setText(display.getText() + "."));

        bt2.addActionListener(e -> display.setText("")); // AC clears everything

        bt1.addActionListener(e -> {  // ⌫ deletes last character
            String text = display.getText();
            if (text.length() > 0)
                display.setText(text.substring(0, text.length() - 1));
        });

        bt20.addActionListener(e -> { // ± negate
            if (!display.getText().isEmpty()) {
                double value = Double.parseDouble(display.getText());
                display.setText(String.valueOf(-value));
            }
        });

        bt21.addActionListener(e -> { // square root
            if (!display.getText().isEmpty()) {
                double value = Double.parseDouble(display.getText());
                display.setText(String.valueOf(Math.sqrt(value)));
            }
        });

        bt4.addActionListener(e -> {
            num1[0] = Double.parseDouble(display.getText());
            operator[0] = "/";
            display.setText("");
        });

        bt8.addActionListener(e -> {
            num1[0] = Double.parseDouble(display.getText());
            operator[0] = "*";
            display.setText("");
        });

        bt12.addActionListener(e -> {
            num1[0] = Double.parseDouble(display.getText());
            operator[0] = "-";
            display.setText("");
        });

        bt16.addActionListener(e -> {
            num1[0] = Double.parseDouble(display.getText());
            operator[0] = "+";
            display.setText("");
        });

        bt3.addActionListener(e -> {
            num1[0] = Double.parseDouble(display.getText());
            operator[0] = "%";
            display.setText("");
        });

        bt19.addActionListener(e -> {
            num2[0] = Double.parseDouble(display.getText());
            double result = switch (operator[0]) {
                case "+" -> num1[0] + num2[0];
                case "-" -> num1[0] - num2[0];
                case "*" -> num1[0] * num2[0];
                case "/" -> num1[0] / num2[0];
                case "%" -> num1[0] % num2[0];
                default -> 0;
            };
            display.setText(String.valueOf(result));
        });

        // ---------- Frame Setup ----------
        frame.setSize(340, 560);
        frame.setBounds(500, 150, 340, 560);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
