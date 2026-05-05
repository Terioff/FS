package model.state;

import model.Order;
import model.OrderStatus;

public class CompletedOrderState implements OrderState {
    @Override
    public void changeStatus(Order order, OrderStatus newStatus) {
        if (newStatus != OrderStatus.COMPLETED) {
            throw new IllegalStateException("Завершенный заказ нельзя перевести в другой статус");
        }
        order.setOrderStatusFromState(newStatus);
    }
}