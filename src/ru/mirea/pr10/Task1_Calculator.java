package ru.mirea.pr10;
import java.awt.*;
import javax.swing.*;

public class Task1_Calculator extends JFrame {
    JTextField num1 = new JTextField(10);
    JTextField num2 = new JTextField(10);
    JButton btnAdd = new JButton("+");
    JButton btnSub = new JButton("-");
    JButton btnMul = new JButton("*");
    JButton btnDiv = new JButton("/");

    public Task1_Calculator() {
        super("Калькулятор (Задание 1)");
        setLayout(new FlowLayout());
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(new JLabel("Число 1:")); add(num1);
        add(new JLabel("Число 2:")); add(num2);
        add(btnAdd); add(btnSub); add(btnMul); add(btnDiv);

        btnAdd.addActionListener(e -> calculate('+'));
        btnSub.addActionListener(e -> calculate('-'));
        btnMul.addActionListener(e -> calculate('*'));
        btnDiv.addActionListener(e -> calculate('/'));
        
        setVisible(true);
    }

    private void calculate(char op) {
        try {
            double x1 = Double.parseDouble(num1.getText().trim());
            double x2 = Double.parseDouble(num2.getText().trim());
            double res = 0;
            switch (op) {
                case '+': res = x1 + x2; break;
                case '-': res = x1 - x2; break;
                case '*': res = x1 * x2; break;
                case '/': 
                    if (x2 == 0) throw new ArithmeticException("Деление на ноль");
                    res = x1 / x2; break;
            }
            JOptionPane.showMessageDialog(this, "Результат = " + res, "Успех", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ошибка ввода или операции!", "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) { new Task1_Calculator(); }
}