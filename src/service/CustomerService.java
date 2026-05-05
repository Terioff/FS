package service;

import model.Customer;

public class CustomerService extends BaseService<Customer> {

    private OrderService orderService;

    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    protected void setId(Customer item, int id) {
        item.setId(id);
    }

    @Override
    protected int getId(Customer item) {
        return item.getId();
    }

    @Override
    protected void updateItem(Customer existing, Customer updated) {
        existing.setFullName(updated.getFullName());
        existing.setPhone(updated.getPhone());
        existing.setEmail(updated.getEmail());
    }

    @Override
    public boolean delete(int id) {
        boolean removed = super.delete(id);
        if (removed && orderService != null) {
            orderService.deleteOrdersByCustomerId(id);
        }
        return removed;
    }
}