package ui.order;

import model.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.List;

public class OrderUI extends JPanel {

    private JTable table;
    private DefaultTableModel tableModel;
    private JButton addButton;
    private JButton editButton;
    private JButton deleteButton;
    private List<Order> orders;

    public OrderUI() {
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Клиент", "Дата создания", "Последнее изменение", "Статус", "Сумма", "Товары"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(tableModel);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        table.getColumnModel().getColumn(6).setCellRenderer(new MultiLineCellRenderer());

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        addButton = new JButton("Создать");
        editButton = new JButton("Статус");
        deleteButton = new JButton("Удалить");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(deleteButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    public void showOrders(List<Order> orders) {
        this.orders = orders;
        tableModel.setRowCount(0);

        if (orders == null) return;

        for (Order order : orders) {
            tableModel.addRow(new Object[]{
                    order.getId(),
                    order.getCustomer().getFullName() +" "+ order.getCustomer().getPhone(),
                    formatDateTime(order.getDateCreatedOrder()),
                    formatDateTime(order.getLatestDataChangesOrder()),
                    order.getOrderStatus(),
                    String.format("%.2f руб.", order.getTotalPrice()),
                    order.getFormattedItems()
            });
        }
    }

    private String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null) return "";
        return dateTime.format(java.time.format.DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));
    }

    public Order getSelectedOrder() {
        int row = table.getSelectedRow();
        if (row == -1 || orders == null || row >= orders.size()) return null;
        return orders.get(row);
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