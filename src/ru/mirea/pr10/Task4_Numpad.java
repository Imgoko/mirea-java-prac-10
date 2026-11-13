package ru.mirea.pr10;
import java.awt.*;
import javax.swing.*;

public class Task4_Numpad extends JFrame {
    public Task4_Numpad() {
        super("Calculator (Задание 4)");
        setSize(300, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JTextField display = new JTextField();
        display.setFont(new Font("Arial", Font.BOLD, 24));
        display.setHorizontalAlignment(JTextField.RIGHT);
        add(display, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new GridLayout(4, 4, 5, 5));
        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", ".", "=", "+"
        };

        for (String text : buttons) {
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 18));
            btnPanel.add(btn);
        }
        add(btnPanel, BorderLayout.CENTER);
        
        setVisible(true);
    }
    public static void main(String[] args) { new Task4_Numpad(); }
}