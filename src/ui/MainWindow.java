package ui;

import dataStorage.DataStorage;
import service.CustomerService;
import service.FurnitureService;
import service.OrderService;
import ui.customer.CustomerLogic;
import ui.customer.CustomerUI;
import ui.furniture.FurnitureLogic;
import ui.furniture.FurnitureUI;
import ui.order.OrderLogic;
import ui.order.OrderUI;

import javax.swing.*;
import java.awt.*;

public class MainWindow extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;

    private CustomerService customerService;
    private FurnitureService furnitureService;
    private OrderService orderService;

    private CustomerUI customerUI;
    private FurnitureUI furnitureUI;
    private OrderUI orderUI;

    public MainWindow() {
        setupDarkTheme();
        initializeServices();
        initializationUI();
        refreshAllTables();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainWindow::new);
    }

    private void initializeServices() {
        customerService = new CustomerService();
        furnitureService = new FurnitureService();
        orderService = new OrderService();

        customerService.setOrderService(orderService);
        furnitureService.setOrderService(orderService);
    }

    private void refreshAllTables() {
        if (customerUI != null) {
            customerUI.showCustomers(customerService.getAll());
        }
        if (furnitureUI != null) {
            furnitureUI.showFurniture(furnitureService.getAll());
        }
        if (orderUI != null) {
            orderUI.showOrders(orderService.getAll());
        }
    }

    private void initializationUI() {
        setTitle("FurniStyle");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(800, 500));
        setSize(900, 600);
        setLocationRelativeTo(null);

        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton saveBtn = new JButton("Сохранить");
        JButton loadBtn = new JButton("Загрузить");

        saveBtn.addActionListener(e -> saveData());
        loadBtn.addActionListener(e -> loadData());

        topPanel.add(saveBtn);
        topPanel.add(loadBtn);
        add(topPanel, BorderLayout.NORTH);

        JPanel sidebar = new JPanel(new GridLayout(3, 1, 5, 5));
        sidebar.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton customersBtn = new JButton("Клиенты");
        JButton furnitureBtn = new JButton("Мебель");
        JButton ordersBtn = new JButton("Заказы");

        sidebar.add(customersBtn);
        sidebar.add(furnitureBtn);
        sidebar.add(ordersBtn);

        add(sidebar, BorderLayout.WEST);

        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        customerUI = new CustomerUI();
        furnitureUI = new FurnitureUI();
        orderUI = new OrderUI();

        OrderLogic orderLogic = new OrderLogic(orderUI, orderService, customerService, furnitureService);

        new CustomerLogic(customerUI, customerService, orderLogic);
        new FurnitureLogic(furnitureUI, furnitureService, orderLogic);

        contentPanel.add(customerUI, "CUSTOMERS");
        contentPanel.add(furnitureUI, "FURNITURE");
        contentPanel.add(orderUI, "ORDERS");

        add(contentPanel, BorderLayout.CENTER);

        customersBtn.addActionListener(e -> cardLayout.show(contentPanel, "CUSTOMERS"));
        furnitureBtn.addActionListener(e -> cardLayout.show(contentPanel, "FURNITURE"));
        ordersBtn.addActionListener(e -> cardLayout.show(contentPanel, "ORDERS"));

        setVisible(true);
    }

    private void saveData() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new java.io.File(System.getProperty("user.home") + "/Desktop"));
        fileChooser.setDialogTitle("Сохранить данные");
        fileChooser.setSelectedFile(new java.io.File("furnistyle_data.json"));

        if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = fileChooser.getSelectedFile().getAbsolutePath();
            if (!path.endsWith(".json")) path += ".json";

            try {
                DataStorage storage = new DataStorage(
                        customerService.getAll(),
                        furnitureService.getAll(),
                        orderService.getAll()
                );
                storage.saveToFile(path);
                JOptionPane.showMessageDialog(this, "Сохранено в:\n" + path);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Ошибка при сохранении:\n" + ex.getMessage() +
                                "\n\nПуть: " + path,
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void loadData() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new java.io.File(System.getProperty("user.home") + "/Desktop"));
        fileChooser.setDialogTitle("Загрузить данные");

        if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            String path = fileChooser.getSelectedFile().getAbsolutePath();
            try {
                DataStorage storage = DataStorage.loadFromFile(path);

                customerService.setItems(storage.getCustomers());
                furnitureService.setItems(storage.getFurniture());
                orderService.setItems(storage.getOrders());

                refreshAllTables();

                JOptionPane.showMessageDialog(this, "Загружено из:\n" + path);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this,
                        "Ошибка при загрузке:\n" + ex.getMessage() +
                                "\n\nПуть: " + path,
                        "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void setupDarkTheme() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            System.err.println("Nimbus не доступен, использую стандартную тему");
        }

        UIManager.put("control", new Color(40, 40, 40));
        UIManager.put("info", new Color(30, 30, 30));
        UIManager.put("nimbusBase", new Color(20, 20, 20));
        UIManager.put("nimbusBlueGrey", new Color(50, 50, 50));
        UIManager.put("nimbusLightBackground", new Color(45, 45, 45));
        UIManager.put("text", new Color(255, 255, 255));
        UIManager.put("nimbusDisabledText", new Color(150, 150, 150));
        UIManager.put("nimbusFocus", new Color(255, 200, 0));

        UIManager.put("Button.background", new Color(60, 60, 60));
        UIManager.put("Button.foreground", new Color(255, 200, 0));
        UIManager.put("Button.select", new Color(80, 80, 80));

        UIManager.put("Table.background", new Color(35, 35, 35));
        UIManager.put("Table.foreground", new Color(255, 255, 255));
        UIManager.put("Table.selectionBackground", new Color(255, 200, 0, 80));
        UIManager.put("Table.selectionForeground", Color.WHITE);
        UIManager.put("Table.gridColor", new Color(60, 60, 60));
        UIManager.put("TableHeader.background", new Color(50, 50, 50));
        UIManager.put("TableHeader.foreground", new Color(255, 200, 0));
        UIManager.put("TableHeader.cellBorder", new Color(70, 70, 70));

        UIManager.put("List.background", new Color(35, 35, 35));
        UIManager.put("List.foreground", Color.WHITE);
        UIManager.put("ComboBox.background", new Color(45, 45, 45));
        UIManager.put("ComboBox.foreground", Color.WHITE);
        UIManager.put("ComboBox.selectionBackground", new Color(255, 200, 0));

        UIManager.put("TextField.background", new Color(50, 50, 50));
        UIManager.put("TextField.foreground", Color.WHITE);
        UIManager.put("TextField.caretForeground", Color.WHITE);
        UIManager.put("TextArea.background", new Color(50, 50, 50));
        UIManager.put("TextArea.foreground", Color.WHITE);

        UIManager.put("ScrollBar.thumb", new Color(255, 200, 0));
        UIManager.put("ScrollBar.track", new Color(40, 40, 40));

        UIManager.put("Panel.background", new Color(35, 35, 35));

        UIManager.put("OptionPane.background", new Color(45, 45, 45));
        UIManager.put("OptionPane.messageForeground", Color.WHITE);
    }
}