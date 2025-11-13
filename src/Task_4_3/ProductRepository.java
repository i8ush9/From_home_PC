package Task_4_3;

public class ProductRepository {

    Products[] Phones = {
            new Products.Phone(Type.PHONE, 699.00, "iPhone 13", "Apple", 3450),
            new Products.Phone(Type.PHONE, 549.00, "S21 FE", "Samsung", 4250),
            new Products.Phone(Type.PHONE, 50.00, "Note 13 super ultra turbo pro max liang hun chi edition", "Xiaomi", 13049)
    };

    public Products[] getPhones() {
        return Phones;
    }

    Products[] Monitors = {
            new Products.Monitor(Type.MONITOR, 199.00, "1920:1080 Full HD", "LG", 144),
            new Products.Monitor(Type.MONITOR, 299.00, "2560:1440 QHD", "Samsung", 165)
    };

    public Products[] getMonitors() {
        return Monitors;
    }
}
