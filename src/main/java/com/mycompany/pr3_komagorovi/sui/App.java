/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr3_komagorovi.sui;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author Student
 */
public class App extends javax.swing.JFrame {
    private HashMap<String, Product> products = new HashMap<>();
private JTable table;
private DefaultTableModel tableModel;
private JTextField nameField;
private JTextField categoryField;
private JTextField priceField;

    public App() {
        setTitle("Товары");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLayout(new BorderLayout());

        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenu editMenu = new JMenu("Edit");
        menuBar.add(fileMenu);
        menuBar.add(editMenu);
        setJMenuBar(menuBar);
        
        JPanel inputPanel = new JPanel(new GridLayout(3, 2));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Добавить товар"));

        inputPanel.add(new JLabel("Название:"));
        nameField = new JTextField();
        inputPanel.add(nameField);

        inputPanel.add(new JLabel("Категория:"));
        categoryField = new JTextField();
        inputPanel.add(categoryField);

        inputPanel.add(new JLabel("Цена (в копейках):"));
        priceField = new JTextField();
        inputPanel.add(priceField);

        JButton addButton = new JButton("Добавить");
        inputPanel.add(new JLabel());
        inputPanel.add(addButton);

        add(inputPanel, BorderLayout.NORTH);

        String[] columnNames = {"Название", "Категория", "Цена (руб.)"};
        tableModel = new DefaultTableModel(columnNames, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText().trim();
                String category = categoryField.getText().trim();
                String priceStr = priceField.getText().trim();

                if (name.isEmpty() || category.isEmpty() || priceStr.isEmpty()) {
                    JOptionPane.showMessageDialog(App.this,
                            "Заполните все поля!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int priceInKopeks;
                try {
                    priceInKopeks = Integer.parseInt(priceStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(App.this,
                            "Цена должна быть целым числом (в копейках)!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                String key = name + "_" + System.currentTimeMillis();

                Product product = new Product(name, category, priceInKopeks);
                products.put(key, product);

                String formattedPrice = product.getPriceFormatted();
                tableModel.addRow(new Object[]{name, category, formattedPrice});

                nameField.setText("");
                categoryField.setText("");
                priceField.setText("");

                JOptionPane.showMessageDialog(App.this,
                        "Товар добавлен успешно!", "Успех", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App());
    }
}

class Product {
    private String name;
    private String category;
    private int priceInKopeks;

    public Product(String name, String category, int priceInKopeks) {
        this.name = name;
        this.category = category;
        this.priceInKopeks = priceInKopeks;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public int getPriceInKopeks() {
        return priceInKopeks;
    }

    public String getPriceFormatted() {
        int rubles = priceInKopeks / 100;
        int kopeks = priceInKopeks % 100;
        return String.format("", rubles, kopeks);
    }
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 479, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 367, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables

