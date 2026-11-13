package ru.mirea.pr10;
import java.awt.*;
import javax.swing.*;

public class Task3_MenuApp extends JFrame {
    public Task3_MenuApp() {
        super("Hello Swing (Задание 3)");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        fileMenu.add(new JMenuItem("Save"));
        fileMenu.add(new JMenuItem("Exit"));
        
        JMenu editMenu = new JMenu("Edit");
        editMenu.add(new JMenuItem("Copy"));
        editMenu.add(new JMenuItem("Cut"));
        editMenu.add(new JMenuItem("Paste"));
        
        JMenu helpMenu = new JMenu("Help");
        
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);
        setJMenuBar(menuBar);

        JPanel btnPanel = new JPanel();
        btnPanel.add(new JButton("Button 1"));
        btnPanel.add(new JButton("Button 2"));
        
        JTextArea textArea = new JTextArea("This is the area you can write text.");
        
        add(btnPanel, BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
        
        setVisible(true);
    }
    public static void main(String[] args) { new Task3_MenuApp(); }
}