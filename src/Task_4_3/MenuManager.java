package Task_4_3;

import java.util.Scanner;

public class MenuManager {

    ProductRepository repository = new ProductRepository();

    Scanner sc = new Scanner(System.in);
    BasketManager bm = new BasketManager();

    public void start() {
        System.out.println("Добро пожаловать в магазин!");

        while (true) {
            showMainMenu();
            int choice = sc.nextInt();
            if (choice == 4) break;
            handleMainMenu(choice);
        }

        System.out.println("Спасибо за посещение!");
        sc.close();
    }

    public void showMainMenu() {
        System.out.println("\n=== Главное меню ===");
        System.out.println("1 - Посмотреть список каталогов");
        System.out.println("2 - Добавить товары в корзину");
        System.out.println("3 - Посмотреть корзину");
        System.out.println("4 - Покинуть программу");
    }

    public void  handleMainMenu(int choice){

        switch (choice) {
            case 1:
                    choseCatalogs();
                return;

            case 2:
                bm.startBm();
                return;

            case 3:
                bm.showBasket();
                return;

            default:
                System.out.println("Неверный выбор!");
                return;
        }

    }

    public void choseCatalogs() {

        System.out.println("\n=== ВЫБЕРИТЕ КАТАЛОГ ===");
        System.out.println("1 - Смартфоны");
        System.out.println("2 - Мониторы");
        System.out.println("3 - Выйти в главное меню");


        while (true){

        System.out.println("Выберете вариант: ");
        int catalog = sc.nextInt();
        sc.nextLine();

        switch (catalog) {
            case 1:
                showPhonesCatalog();
                break;

            case 2:
                showMonitorCatalog();
                break;

            case 3:
                System.out.println("Возврат в главное меню...");
                return;

            default:
                System.out.println("Неверный выбор!");
                break;
            }
        }
    }

    public void showPhonesCatalog(){

        Products[] Phones = repository.getPhones();

        for (int i=0;i<Phones.length;i++){
            System.out.println((Phones[i]).toString());
            (Phones[i]).description();
            System.out.println("-".repeat(80));
        }

    };

    public void showMonitorCatalog(){

        Products[] Monitors = repository.getMonitors();

        for (int i=0;i<Monitors.length;i++){
            System.out.println(Monitors[i].toString());
            (Monitors[i]).description();
            System.out.println("-".repeat(80));
        }

    };

}



