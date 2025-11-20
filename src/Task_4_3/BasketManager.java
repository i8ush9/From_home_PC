package Task_4_3;

import java.util.Scanner;
import java.util.ArrayList;

public class BasketManager {

    ProductRepository repository = new ProductRepository();

    Scanner sc = new Scanner(System.in);
    private ArrayList<Products> basket = new ArrayList<>();

    private Products[] getPhones() {
        return repository.getPhones();
    }

    private Products[] getMonitors() {
        return repository.getMonitors();
    }

    public void startBm(){
        System.out.println("Введите название каталога ");
        String catalogName = sc.nextLine();
        System.out.println("Введите название товара");
        String itemName = sc.nextLine();

        findProduct(itemName, catalogName);
    }

    public void findProduct(String itemName, String catalogName){
        Products[] products;

        switch (catalogName.toLowerCase()){
            case("phones"):
                products = getPhones();
                break;
            case("monitors"):
                products = getMonitors();
                break;
            default:
                System.out.println("Каталог не найден: " + catalogName);
                return;
        }

        for (int i=0;i< products.length;i++) {
            if (products[i].getModel().equalsIgnoreCase(itemName)) {
                basket.add(products[i]);
                System.out.println("Товар '" + products[i].getModel() + "' добавлен в корзину");
                return;
            }
        }
        System.out.println("Товар не найден");
    }

    public void showBasket() {
        if (basket.isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }

        System.out.println("=== СОДЕРЖИМОЕ КОРЗИНЫ ===");
        for (int i = 0; i < basket.size(); i++) {
            System.out.println((i + 1) + ". " + basket.get(i));
        }
    }
}
