package ui.furniture;

import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FurnitureUI extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;

    public FurnitureUI() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Название", "Категория", "Цена", "Статус", "Особенности"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addButton = new JButton("Добавить");
        editButton = new JButton("Редактировать");
        deleteButton = new JButton("Удалить");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    public void showFurniture(List<Furniture> furniture) {
        tableModel.setRowCount(0);
        for (Furniture f : furniture) {
            String specifics = "";
            if (f instanceof Divan) {
                specifics = "Механизм: " + ((Divan) f).getTransformationMechanism();
            } else if (f instanceof Table) {
                specifics = "Форма столешницы: " + ((Table) f).getTopShape();
            } else if (f instanceof Shkaf) {
                specifics = "Двери: " + ((Shkaf) f).getDoors() + ", полки: " + ((Shkaf) f).getShelves();
            } else if (f instanceof Kreslo) {
                specifics = "Ножек: " + ((Kreslo) f).getLegs() + ", подлокотники: " + (((Kreslo) f).isHasPodlocotniki() ? "есть" : "нет");
            } else if (f instanceof OtherFurniture) {
                specifics = ((OtherFurniture) f).getAdditionalInfo();
            }
            tableModel.addRow(new Object[]{
                    f.getId(),
                    f.getName(),
                    f.getCategory(),
                    f.getPrice(),
                    f.getStatus(),
                    specifics
            });
        }
    }

    public int getSelectedFurnitureId() {
        int row = table.getSelectedRow();
        if (row == -1) return -1;
        return (int) tableModel.getValueAt(row, 0);
    }

    public JButton getAddButton() {
        return addButton;
    }

    public JButton getEditButton() {
        return editButton;
    }

    public JButton getDeleteButton() {
        return deleteButton;
    }
}