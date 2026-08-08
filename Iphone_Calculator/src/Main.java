import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculator");
        frame.setLayout(null);

        JTextField display = new JTextField();
        display.setBounds(2, 150, 206, 45);
        display.setFont(new Font("Segoe UI", Font.BOLD, 22));
        display.setHorizontalAlignment(JTextField.RIGHT);
        frame.add(display);

        // Variables for storing values
        final double[] num1 = {0};
        final double[] num2 = {0};
        final String[] operator = {""};

        // Row 1
        JButton bt1 = new JButton("⌫");
        bt1.setBounds(2, 200, 50, 45);
        frame.add(bt1);

        JButton bt2 = new JButton("AC");
        bt2.setBounds(54, 200, 50, 45);
        frame.add(bt2);

        JButton bt3 = new JButton("%");
        bt3.setBounds(106, 200, 50, 45);
        bt3.setFont(new Font("Segoe UI", Font.BOLD, 18));
        frame.add(bt3);

        JButton bt4 = new JButton("/");
        bt4.setFont(new Font("Segoe UI", Font.BOLD, 22));
        bt4.setBounds(158, 200, 50, 45);
        frame.add(bt4);

        // Row 2
        JButton bt5 = new JButton("7");
        bt5.setBounds(2, 250, 50, 45);
        frame.add(bt5);

        JButton bt6 = new JButton("8");
        bt6.setBounds(54, 250, 50, 45);
        frame.add(bt6);

        JButton bt7 = new JButton("9");
        bt7.setBounds(106, 250, 50, 45);
        frame.add(bt7);

        JButton bt8 = new JButton("*");
        bt8.setBounds(158, 250, 50, 45);
        bt8.setFont(new Font("Segoe UI", Font.BOLD, 22));
        frame.add(bt8);

        // Row 3
        JButton bt9 = new JButton("4");
        bt9.setBounds(2, 300, 50, 45);
        frame.add(bt9);

        JButton bt10 = new JButton("5");
        bt10.setBounds(54, 300, 50, 45);
        frame.add(bt10);

        JButton bt11 = new JButton("6");
        bt11.setBounds(106, 300, 50, 45);
        frame.add(bt11);

        JButton bt12 = new JButton("-");
        bt12.setBounds(158, 300, 50, 45);
        bt12.setFont(new Font("Segoe UI", Font.BOLD, 22));
        frame.add(bt12);

        // Row 4
        JButton bt13 = new JButton("1");
        bt13.setBounds(2, 350, 50, 45);
        frame.add(bt13);

        JButton bt14 = new JButton("2");
        bt14.setBounds(54, 350, 50, 45);
        frame.add(bt14);

        JButton bt15 = new JButton("3");
        bt15.setBounds(106, 350, 50, 45);
        frame.add(bt15);

        JButton bt16 = new JButton("+");
        bt16.setBounds(158, 350, 50, 45);
        bt16.setFont(new Font("Segoe UI", Font.BOLD, 20));
        frame.add(bt16);

        // Row 5
        JButton bt17 = new JButton("0");
        bt17.setBounds(2, 400, 102, 45);
        frame.add(bt17);

        JButton bt18 = new JButton(".");
        bt18.setBounds(106, 400, 50, 45);
        bt18.setFont(new Font("Segoe UI", Font.BOLD, 20));
        frame.add(bt18);

        JButton bt19 = new JButton("=");
        bt19.setBounds(158, 400, 50, 45);
        bt19.setFont(new Font("Segoe UI", Font.BOLD, 21));
        frame.add(bt19);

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
            double result = 0;
            switch (operator[0]) {
                case "+": result = num1[0] + num2[0]; break;
                case "-": result = num1[0] - num2[0]; break;
                case "*": result = num1[0] * num2[0]; break;
                case "/": result = num1[0] / num2[0]; break;
                case "%": result = num1[0] % num2[0]; break;
            }
            display.setText(String.valueOf(result));
        });

        // ---------- Frame Setup ----------
        frame.setSize(230, 500);
        frame.setBounds(550, 200, 230, 500);
        frame.setDefaultCloseOperation(EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
