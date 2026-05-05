package ui.customer;

import model.Customer;
import service.CustomerService;
import ui.order.OrderLogic;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class CustomerLogic {

    private CustomerUI ui;
    private CustomerService service;
    private OrderLogic orderLogic;

    public CustomerLogic(CustomerUI ui, CustomerService service, OrderLogic orderLogic) {
        this.ui = ui;
        this.service = service;
        this.orderLogic = orderLogic;
        initListeners();
    }

    public void refreshTable() {
        List<Customer> customers = service.getAll();
        ui.showCustomers(customers);
    }

    private void initListeners() {
        ui.getAddButton().addActionListener(e -> showCustomerDialog(null));
        ui.getEditButton().addActionListener(e -> editCustomer());
        ui.getDeleteButton().addActionListener(e -> deleteCustomer());
    }

    private void showCustomerDialog(Customer customer) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(ui), true);
        dialog.setTitle(customer == null ? "Добавить клиента" : "Редактировать клиента");
        dialog.setLayout(new BorderLayout());
        dialog.setMinimumSize(new Dimension(350, 200));
        dialog.setSize(400, 250);
        dialog.setLocationRelativeTo(ui);

        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JTextField nameField = new JTextField(customer == null ? "" : customer.getFullName());
        JTextField phoneField = new JTextField(customer == null ? "" : customer.getPhone());
        JTextField emailField = new JTextField(customer == null ? "" : customer.getEmail());

        panel.add(new JLabel("ФИО:"));
        panel.add(nameField);
        panel.add(new JLabel("Телефон:"));
        panel.add(phoneField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton okButton = new JButton("OK");
        JButton cancelButton = new JButton("Отмена");

        okButton.addActionListener(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();

            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(dialog, "ФИО не может быть пустым");
                return;
            }

            if (customer == null) {
                Customer newCustomer = new Customer(0, name, phone, email);
                service.add(newCustomer);
            } else {
                customer.setFullName(name);
                customer.setPhone(phone);
                customer.setEmail(email);
                service.update(customer);
            }

            refreshTable();
            dialog.dispose();
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        dialog.add(panel, BorderLayout.CENTER);
        dialog.add(buttonPanel, BorderLayout.SOUTH);
        dialog.setVisible(true);
    }

    private void editCustomer() {
        int row = ui.getTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(ui, "Выберите клиента");
            return;
        }

        Customer customer = ui.getCustomerAtRow(row);
        showCustomerDialog(customer);
    }

    private void deleteCustomer() {
        int row = ui.getTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(ui, "Выберите клиента");
            return;
        }

        Customer customer = ui.getCustomerAtRow(row);

        int confirm = JOptionPane.showConfirmDialog(ui,
                "Удалить клиента " + customer.getFullName() + "?",
                "Подтверждение", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            service.delete(customer.getId());
            refreshTable();
            if (orderLogic != null) {
                orderLogic.refreshTable();
            }
        }
    }
}