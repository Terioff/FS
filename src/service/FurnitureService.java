package service;

import model.Furniture;

public class FurnitureService extends BaseService<Furniture> {

    private OrderService orderService;

    public void setOrderService(OrderService orderService) {
        this.orderService = orderService;
    }

    @Override
    protected void setId(Furniture item, int id) {
        item.setId(id);
    }

    @Override
    protected int getId(Furniture item) {
        return item.getId();
    }

    @Override
    protected void updateItem(Furniture existing, Furniture updated) {
        existing.setName(updated.getName());
        existing.setCategory(updated.getCategory());
        existing.setPrice(updated.getPrice());
        existing.setStatus(updated.getStatus());
    }

    @Override
    public boolean delete(int id) {
        boolean removed = super.delete(id);
        if (removed && orderService != null) {
            orderService.deleteOrdersByFurnitureId(id);
        }
        return removed;
    }
}