package service;

import model.Order;

public class OrderService extends BaseService<Order> {

    @Override
    protected void setId(Order item, int id) {
        item.setId(id);
    }

    @Override
    protected int getId(Order item) {
        return item.getId();
    }

    @Override
    protected void updateItem(Order existing, Order updated) {
        existing.setCustomer(updated.getCustomer());
        existing.setOrderItems(updated.getOrderItems());
        existing.setOrderStatus(updated.getOrderStatus());
        existing.setLatestDataChangesOrder(updated.getLatestDataChangesOrder());
    }

    public void deleteOrdersByCustomerId(int customerId) {
        boolean removed = items.removeIf(order -> order.getCustomer().getId() == customerId);
        if (removed) {
            notifyListeners();
        }
    }

    public void deleteOrdersByFurnitureId(int furnitureId) {
        boolean removed = items.removeIf(order -> order.getOrderItems().stream()
                .anyMatch(item -> item.getFurniture().getId() == furnitureId));
        if (removed) {
            notifyListeners();
        }
    }

    public void createOrder(Order order) {
        add(order);
    }
}