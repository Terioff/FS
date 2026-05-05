package ui.order;

import model.*;
import service.CustomerService;
import service.FurnitureService;
import service.OrderService;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderLogic {

    private OrderUI ui;
    private OrderService orderService;
    private CustomerService customerService;
    private FurnitureService furnitureService;

    public OrderLogic(OrderUI ui, OrderService orderService,
                      CustomerService customerService, FurnitureService furnitureService) {
        this.ui = ui;
        this.orderService = orderService;
        this.customerService = customerService;
        this.furnitureService = furnitureService;
        initListeners();
    }

    public void refreshTable() {
        List<Order> orders = orderService.getAll();
        ui.showOrders(orders);
    }

    private void initListeners() {
        ui.getAddButton().addActionListener(e -> showOrderDialog(null));
        ui.getEditButton().addActionListener(e -> changeOrderStatus());
        ui.getDeleteButton().addActionListener(e -> deleteOrder());
    }

    private void showOrderDialog(Order order) {
        List<Customer> customers = customerService.getAll();
        List<Furniture> furnitureList = furnitureService.getAll();

        if (customers.isEmpty()) {
            JOptionPane.showMessageDialog(ui, "Нет клиентов. Сначала добавьте клиентов");
            return;
        }

        if (furnitureList.isEmpty()) {
            JOptionPane.showMessageDialog(ui, "Нет товаров. Сначала добавьте мебель");
            return;
        }

        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(ui), true);
        dialog.setTitle(order == null ? "Создать заказ" : "Редактировать заказ");
        dialog.setLayout(new BorderLayout());
        dialog.setMinimumSize(new Dimension(350, 200));
        dialog.setSize(500, 400);
        dialog.setLocationRelativeTo(ui);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel topPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JComboBox<Customer> customerCombo = new JComboBox<>(customers.toArray(new Customer[0]));
        if (order != null) {
            customerCombo.setSelectedItem(order.getCustomer());
        }

        OrderStatus[] statuses = OrderStatus.values();
        JComboBox<OrderStatus> statusCombo = new JComboBox<>(statuses);
        if (order != null) {
            statusCombo.setSelectedItem(order.getOrderStatus());
        } else {
            statusCombo.setSelectedItem(OrderStatus.CREATED);
        }

        topPanel.add(new JLabel("Клиент:"));
        topPanel.add(customerCombo);
        topPanel.add(new JLabel("Статус:"));
        topPanel.add(statusCombo);

        mainPanel.add(topPanel, BorderLayout.NORTH);

        DefaultListModel<OrderItem> listModel = new DefaultListModel<>();
        JList<OrderItem> itemList = new JList<>(listModel);
        itemList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        if (order != null && order.getOrderItems() != null) {
            for (OrderItem item : order.getOrderItems()) {
                listModel.addElement(item);
            }
        }

        JScrollPane scrollPane = new JScrollPane(itemList);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Позиции заказа"));
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel itemButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton addItemBtn = new JButton("Добавить товар");
        JButton removeItemBtn = new JButton("Удалить товар");

        itemButtonPanel.add(addItemBtn);
        itemButtonPanel.add(removeItemBtn);

        mainPanel.add(itemButtonPanel, BorderLayout.SOUTH);

        addItemBtn.addActionListener(e -> {
            Furniture[] furnitureArray = furnitureList.toArray(new Furniture[0]);
            JComboBox<Furniture> furnitureCombo = new JComboBox<>(furnitureArray);
            JTextField countField = new JTextField("1");

            DefaultComboBoxModel<Furniture> filteredModel = new DefaultComboBoxModel<>();
            for (Furniture f : furnitureList) {
                if (f.getStatus() != Status.SNATO_S_PROIZVODSTVA) {
                    filteredModel.addElement(f);
                }
            }
            furnitureCombo.setModel(filteredModel);

            if (filteredModel.getSize() == 0) {
                JOptionPane.showMessageDialog(dialog,
                        "Нет доступной мебели для заказа (вся мебель снята с производства)",
                        "Ошибка", JOptionPane.WARNING_MESSAGE);
                return;
            }

            JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
            panel.add(new JLabel("Товар:"));
            panel.add(furnitureCombo);
            panel.add(new JLabel("Количество:"));
            panel.add(countField);

            int result = JOptionPane.showConfirmDialog(dialog, panel,
                    "Добавить товар", JOptionPane.OK_CANCEL_OPTION);

            if (result == JOptionPane.OK_OPTION) {
                try {
                    Furniture selected = (Furniture) furnitureCombo.getSelectedItem();
                    int count = Integer.parseInt(countField.getText().trim());
                    if (count > 0) {
                        if (selected.getStatus() == Status.SNATO_S_PROIZVODSTVA) {
                            JOptionPane.showMessageDialog(dialog,
                                    "Мебель '" + selected.getName() + "' снята с производства и не может быть добавлена в заказ",
                                    "Ошибка", JOptionPane.WARNING_MESSAGE);
                            return;
                        }
                        OrderItem item = new OrderItem(selected, count, selected.getPrice());
                        listModel.addElement(item);
                    } else {
                        JOptionPane.showMessageDialog(dialog, "Количество должно быть больше 0");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(dialog, "Некорректное количество");
                }
            }
        });

        removeItemBtn.addActionListener(e -> {
            OrderItem selected = itemList.getSelectedValue();
            if (selected != null) {
                listModel.removeElement(selected);
            } else {
                JOptionPane.showMessageDialog(dialog, "Выберите товар для удаления");
            }
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton okButton = new JButton("OK");
        JButton cancelButton = new JButton("Отмена");

        okButton.addActionListener(e -> {
            List<OrderItem> items = new ArrayList<>();
            for (int i = 0; i < listModel.size(); i++) {
                items.add(listModel.get(i));
            }

            if (items.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "Добавьте хотя бы один товар");
                return;
            }

            Customer selectedCustomer = (Customer) customerCombo.getSelectedItem();
            OrderStatus selectedStatus = (OrderStatus) statusCombo.getSelectedItem();

            if (order == null) {
                Order newOrder = new Order(
                        0,
                        selectedCustomer,
                        items,
                        selectedStatus,
                        LocalDateTime.now(),
                        LocalDateTime.now()
                );
                orderService.createOrder(newOrder);
            } else {
                order.setCustomer(selectedCustomer);
                order.setOrderItems(items);
                order.setOrderStatus(selectedStatus);
                order.setLatestDataChangesOrder(LocalDateTime.now());
                orderService.update(order);
            }

            refreshTable();
            dialog.dispose();
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        bottomPanel.add(okButton);
        bottomPanel.add(cancelButton);

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(mainPanel, BorderLayout.CENTER);
        contentPanel.add(bottomPanel, BorderLayout.SOUTH);

        dialog.add(contentPanel);
        dialog.setVisible(true);
    }

    private void changeOrderStatus() {
        Order order = ui.getSelectedOrder();
        if (order == null) {
            JOptionPane.showMessageDialog(ui, "Выберите заказ");
            return;
        }

        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(ui), true);
        dialog.setTitle("Изменить статус заказа");
        dialog.setLayout(new BorderLayout());
        dialog.setMinimumSize(new Dimension(250, 250));
        dialog.setSize(250, 250);
        dialog.setLocationRelativeTo(ui);

        JPanel panel = new JPanel(new GridLayout(2, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        OrderStatus[] statuses = OrderStatus.values();
        JComboBox<OrderStatus> statusCombo = new JComboBox<>(statuses);
        statusCombo.setSelectedItem(order.getOrderStatus());

        panel.add(new JLabel("Заказ №" + order.getId()));
        panel.add(new JLabel(order.getCustomer().getFullName()));
        panel.add(new JLabel("Новый статус:"));
        panel.add(statusCombo);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton okButton = new JButton("OK");
        JButton cancelButton = new JButton("Отмена");

        okButton.addActionListener(e -> {
            OrderStatus newStatus = (OrderStatus) statusCombo.getSelectedItem();
            if (newStatus != order.getOrderStatus()) {
                order.setStatus(newStatus);
                orderService.update(order);
                refreshTable();
            }
            dialog.dispose();
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void deleteOrder() {
        Order order = ui.getSelectedOrder();
        if (order == null) {
            JOptionPane.showMessageDialog(ui, "Выберите заказ");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(ui,
                "Удалить заказ №" + order.getId() + "?",
                "Подтверждение", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            orderService.delete(order.getId());
            refreshTable();
        }
    }
}