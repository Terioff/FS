package model;

public enum OrderStatus {
    CREATED, CONFIRMED, IN_PROGRESS, COMPLETED, CANCELLED;

    @Override
    public String toString() {
        switch (this) {
            case CREATED:
                return "Создан";
            case CONFIRMED:
                return "Подтвержден";
            case IN_PROGRESS:
                return "В обработке";
            case COMPLETED:
                return "Завершен";
            case CANCELLED:
                return "Отменен";
            default:
                return super.toString();
        }
    }
}