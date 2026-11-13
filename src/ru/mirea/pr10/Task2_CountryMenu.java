package ru.mirea.pr10;
import java.awt.*;
import javax.swing.*;

public class Task2_CountryMenu extends JFrame {
    public Task2_CountryMenu() {
        super("Hello Swing (Задание 2)");
        setLayout(new FlowLayout());
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String[] countries = {"Australia", "China", "England", "Russia"};
        JComboBox<String> comboBox = new JComboBox<>(countries);
        JLabel infoLabel = new JLabel("Выберите страну");
        
        comboBox.addActionListener(e -> {
            String selected = (String) comboBox.getSelectedItem();
            switch (selected) {
                case "Australia": infoLabel.setText("Австралия: столица Канберра."); break;
                case "China": infoLabel.setText("Китай: столица Пекин."); break;
                case "England": infoLabel.setText("Англия: столица Лондон."); break;
                case "Russia": infoLabel.setText("Россия: столица Москва."); break;
            }
        });

        add(comboBox);
        add(infoLabel);
        setVisible(true);
    }
    public static void main(String[] args) { new Task2_CountryMenu(); }
}