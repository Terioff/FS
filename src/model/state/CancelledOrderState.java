package model.state;

import model.Order;
import model.OrderStatus;

public class CancelledOrderState implements OrderState {
    @Override
    public void changeStatus(Order order, OrderStatus newStatus) {
        if (newStatus != OrderStatus.CANCELLED) {
            throw new IllegalStateException("Отмененный заказ нельзя перевести в другой статус");
        }
        order.setOrderStatusFromState(newStatus);
    }
}