package model.state;

import model.Order;
import model.OrderStatus;

public class InProgressOrderState implements OrderState {
    @Override
    public void changeStatus(Order order, OrderStatus newStatus) {
        order.setOrderStatusFromState(newStatus);
    }
}