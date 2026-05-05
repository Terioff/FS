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
        items.removeIf(order -> order.getCustomer().getId() == customerId);
    }

    public void deleteOrdersByFurnitureId(int furnitureId) {
        items.removeIf(order -> order.getOrderItems().stream()
                .anyMatch(item -> item.getFurniture().getId() == furnitureId));
    }

    public void createOrder(Order order) {
        add(order);
    }
}