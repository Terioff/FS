package ui.furniture;

import model.*;
import service.FurnitureService;
import ui.order.OrderLogic;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FurnitureLogic {

    private FurnitureUI ui;
    private FurnitureService service;
    private OrderLogic orderLogic;

    public FurnitureLogic(FurnitureUI ui, FurnitureService service, OrderLogic orderLogic) {
        this.ui = ui;
        this.service = service;
        this.orderLogic = orderLogic;
        initListeners();
    }

    public void refreshTable() {
        List<Furniture> furniture = service.getAll();
        ui.showFurniture(furniture);
    }

    private void initListeners() {
        ui.getAddButton().addActionListener(e -> showFurnitureDialog(null));
        ui.getEditButton().addActionListener(e -> editFurniture());
        ui.getDeleteButton().addActionListener(e -> deleteFurniture());
    }

    private void showFurnitureDialog(Furniture furniture) {
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(ui), true);
        dialog.setTitle(furniture == null ? "Добавить мебель" : "Редактировать мебель");
        dialog.setLayout(new BorderLayout());
        dialog.setMinimumSize(new Dimension(550, 400));
        dialog.setSize(550, 450);
        dialog.setLocationRelativeTo(ui);

        JPanel mainPanel = new JPanel(new BorderLayout());

        JPanel basePanel = new JPanel(new GridLayout(5, 2, 10, 10));
        basePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JTextField nameField = new JTextField(furniture == null ? "" : furniture.getName());
        JTextField priceField = new JTextField(furniture == null ? "" : String.valueOf(furniture.getPrice()));

        String[] types = {"Диван", "Стол", "Шкаф", "Кресло", "Другое"};
        JComboBox<String> typeCombo = new JComboBox<>(types);

        String currentType = "";
        if (furniture != null) {
            if (furniture instanceof Divan) currentType = "Диван";
            else if (furniture instanceof Table) currentType = "Стол";
            else if (furniture instanceof Shkaf) currentType = "Шкаф";
            else if (furniture instanceof Kreslo) currentType = "Кресло";
            else currentType = "Другое";
            typeCombo.setSelectedItem(currentType);
        }

        JTextField categoryField = new JTextField(furniture == null ? "" : furniture.getCategory());

        Status[] statuses = Status.values();
        JComboBox<Status> statusCombo = new JComboBox<>(statuses);
        if (furniture != null) {
            statusCombo.setSelectedItem(furniture.getStatus());
        }

        basePanel.add(new JLabel("Тип:"));
        basePanel.add(typeCombo);
        basePanel.add(new JLabel("Название:"));
        basePanel.add(nameField);
        basePanel.add(new JLabel("Категория:"));
        basePanel.add(categoryField);
        basePanel.add(new JLabel("Цена (руб):"));
        basePanel.add(priceField);
        basePanel.add(new JLabel("Статус:"));
        basePanel.add(statusCombo);

        mainPanel.add(basePanel, BorderLayout.NORTH);

        JPanel specificPanel = new JPanel(new GridLayout(0, 2, 10, 10));
        specificPanel.setBorder(BorderFactory.createTitledBorder("Дополнительные характеристики"));

        JTextField mechanismField = new JTextField();
        JTextField topShapeField = new JTextField();
        JTextField doorsField = new JTextField();
        JTextField shelvesField = new JTextField();
        JTextField legsField = new JTextField();
        JCheckBox podlocotnikCheck = new JCheckBox("Есть подлокотники");
        JTextField additionalInfoField = new JTextField();

        if (furniture != null) {
            if (furniture instanceof Divan) {
                mechanismField.setText(((Divan) furniture).getTransformationMechanism());
            } else if (furniture instanceof Table) {
                topShapeField.setText(((Table) furniture).getTopShape());
            } else if (furniture instanceof Shkaf) {
                doorsField.setText(String.valueOf(((Shkaf) furniture).getDoors()));
                shelvesField.setText(String.valueOf(((Shkaf) furniture).getShelves()));
            } else if (furniture instanceof Kreslo) {
                legsField.setText(String.valueOf(((Kreslo) furniture).getLegs()));
                podlocotnikCheck.setSelected(((Kreslo) furniture).isHasPodlocotniki());
            } else if (furniture instanceof OtherFurniture) {
                additionalInfoField.setText(((OtherFurniture) furniture).getAdditionalInfo());
            }
        }

        JPanel divanPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        divanPanel.add(new JLabel("Механизм трансформации:"));
        divanPanel.add(mechanismField);

        JPanel tablePanel = new JPanel(new GridLayout(1, 2, 10, 10));
        tablePanel.add(new JLabel("Форма столешницы:"));
        tablePanel.add(topShapeField);

        JPanel shkafPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        shkafPanel.add(new JLabel("Количество дверей:"));
        shkafPanel.add(doorsField);
        shkafPanel.add(new JLabel("Количество полок:"));
        shkafPanel.add(shelvesField);

        JPanel kresloPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        kresloPanel.add(new JLabel("Количество ножек:"));
        kresloPanel.add(legsField);
        kresloPanel.add(new JLabel());
        kresloPanel.add(podlocotnikCheck);

        JPanel otherPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        otherPanel.add(new JLabel("Дополнительная информация:"));
        otherPanel.add(additionalInfoField);

        CardLayout cardLayout = new CardLayout();
        JPanel cardPanel = new JPanel(cardLayout);
        cardPanel.add(divanPanel, "Диван");
        cardPanel.add(tablePanel, "Стол");
        cardPanel.add(shkafPanel, "Шкаф");
        cardPanel.add(kresloPanel, "Кресло");
        cardPanel.add(otherPanel, "Другое");
        specificPanel.add(cardPanel);

        typeCombo.addActionListener(e -> {
            String selected = (String) typeCombo.getSelectedItem();
            cardLayout.show(cardPanel, selected);
        });
        cardLayout.show(cardPanel, (String) typeCombo.getSelectedItem());

        mainPanel.add(specificPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JButton okButton = new JButton("OK");
        JButton cancelButton = new JButton("Отмена");

        okButton.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                String category = categoryField.getText().trim();
                double price = Double.parseDouble(priceField.getText().trim());
                Status status = (Status) statusCombo.getSelectedItem();
                String type = (String) typeCombo.getSelectedItem();

                if (name.isEmpty()) {
                    JOptionPane.showMessageDialog(dialog, "Название не может быть пустым");
                    return;
                }
                if (price <= 0) {
                    JOptionPane.showMessageDialog(dialog, "Цена должна быть положительной");
                    return;
                }

                Furniture newFurniture = null;
                if (furniture == null) {
                    switch (type) {
                        case "Диван":
                            newFurniture = new Divan(name, price, status, mechanismField.getText().trim());
                            break;
                        case "Стол":
                            newFurniture = new Table(name, price, status, topShapeField.getText().trim());
                            break;
                        case "Шкаф":
                            try {
                                int doors = Integer.parseInt(doorsField.getText().trim());
                                int shelves = Integer.parseInt(shelvesField.getText().trim());
                                newFurniture = new Shkaf(name, price, status, doors, shelves);
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(dialog, "Количество дверей и полок должно быть числом");
                                return;
                            }
                            break;
                        case "Кресло":
                            try {
                                int legs = Integer.parseInt(legsField.getText().trim());
                                newFurniture = new Kreslo(name, price, status, legs, podlocotnikCheck.isSelected());
                            } catch (NumberFormatException ex) {
                                JOptionPane.showMessageDialog(dialog, "Количество ножек должно быть числом");
                                return;
                            }
                            break;
                        default:
                            newFurniture = new OtherFurniture(name, category.isEmpty() ? type : category, price, status,
                                    additionalInfoField.getText().trim());
                            break;
                    }
                    service.add(newFurniture);
                } else {
                    furniture.setName(name);
                    furniture.setCategory(category.isEmpty() ? type : category);
                    furniture.setPrice(price);
                    furniture.setStatus(status);
                    if (furniture instanceof Divan) {
                        ((Divan) furniture).setTransformationMechanism(mechanismField.getText().trim());
                    } else if (furniture instanceof Table) {
                        ((Table) furniture).setTopShape(topShapeField.getText().trim());
                    } else if (furniture instanceof Shkaf) {
                        try {
                            ((Shkaf) furniture).setDoors(Integer.parseInt(doorsField.getText().trim()));
                            ((Shkaf) furniture).setShelves(Integer.parseInt(shelvesField.getText().trim()));
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(dialog, "Количество дверей и полок должно быть числом");
                            return;
                        }
                    } else if (furniture instanceof Kreslo) {
                        try {
                            ((Kreslo) furniture).setLegs(Integer.parseInt(legsField.getText().trim()));
                            ((Kreslo) furniture).setHasPodlocotniki(podlocotnikCheck.isSelected());
                        } catch (NumberFormatException ex) {
                            JOptionPane.showMessageDialog(dialog, "Количество ножек должно быть числом");
                            return;
                        }
                    } else if (furniture instanceof OtherFurniture) {
                        ((OtherFurniture) furniture).setAdditionalInfo(additionalInfoField.getText().trim());
                    }
                    service.update(furniture);
                }

                refreshTable();
                dialog.dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(dialog, "Некорректная цена");
            }
        });

        cancelButton.addActionListener(e -> dialog.dispose());

        buttonPanel.add(okButton);
        buttonPanel.add(cancelButton);

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.add(mainPanel, BorderLayout.CENTER);
        contentPanel.add(buttonPanel, BorderLayout.SOUTH);

        dialog.add(contentPanel);
        dialog.setVisible(true);
    }

    private void editFurniture() {
        int id = ui.getSelectedFurnitureId();
        if (id == -1) {
            JOptionPane.showMessageDialog(ui, "Выберите мебель");
            return;
        }

        Furniture furniture = service.findById(id);
        if (furniture != null) {
            showFurnitureDialog(furniture);
        }
    }

    private void deleteFurniture() {
        int id = ui.getSelectedFurnitureId();
        if (id == -1) {
            JOptionPane.showMessageDialog(ui, "Выберите мебель");
            return;
        }

        Furniture furniture = service.findById(id);

        int confirm = JOptionPane.showConfirmDialog(ui,
                "Удалить мебель '" + furniture.getName() + "'?",
                "Подтверждение", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            service.delete(id);
            refreshTable();
            if (orderLogic != null) {
                orderLogic.refreshTable();
            }
        }
    }
}