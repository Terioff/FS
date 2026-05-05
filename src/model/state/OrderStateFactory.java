package model.state;

import model.OrderStatus;

public class OrderStateFactory {
    public OrderState createState(OrderStatus status) {
        if (status == OrderStatus.CONFIRMED) {
            return new ConfirmedOrderState();
        }
        if (status == OrderStatus.IN_PROGRESS) {
            return new InProgressOrderState();
        }
        if (status == OrderStatus.COMPLETED) {
            return new CompletedOrderState();
        }
        if (status == OrderStatus.CANCELLED) {
            return new CancelledOrderState();
        }
        return new CreatedOrderState();
    }
}