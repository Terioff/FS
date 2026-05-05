package model;

public enum Status {
    V_NALICHII, POD_ZAKAZ, SNATO_S_PROIZVODSTVA;

    @Override
    public String toString() {
        switch (this) {
            case V_NALICHII:
                return "В наличии";
            case POD_ZAKAZ:
                return "Под заказ";
            case SNATO_S_PROIZVODSTVA:
                return "Снято с производства";
        }
        return super.toString();
    }
}

