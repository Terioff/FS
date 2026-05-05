package factory;

import model.Divan;
import model.Furniture;
import model.Kreslo;
import model.OtherFurniture;
import model.Shkaf;
import model.Status;
import model.Table;

public class FurnitureFactory {

    public Furniture createFurniture(String type, String name, String category, double price, Status status,
                                     String mechanism, String topShape, int doors, int shelves,
                                     int legs, boolean hasPodlocotniki, String additionalInfo) {
        if (type.equals("Диван")) {
            return new Divan(name, price, status, mechanism);
        }

        if (type.equals("Стол")) {
            return new Table(name, price, status, topShape);
        }

        if (type.equals("Шкаф")) {
            return new Shkaf(name, price, status, doors, shelves);
        }

        if (type.equals("Кресло")) {
            return new Kreslo(name, price, status, legs, hasPodlocotniki);
        }

        String finalCategory = category;
        if (finalCategory == null || finalCategory.trim().isEmpty()) {
            finalCategory = type;
        }
        return new OtherFurniture(name, finalCategory, price, status, additionalInfo);
    }
}