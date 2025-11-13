package Task_4_3;

public class MenuManager {

    ProductRepository rep = new ProductRepository();

    public void showCatalogs(){
        System.out.println("\n=== ВЫБЕРИТЕ КАТАЛОГ ===");
        System.out.println("1 - Смартфоны");
        System.out.println("2 - Мониторы");
        System.out.println("3 - Выйти");
        System.out.print("Ваш выбор: ");
    }

    public void showOptions(){
        System.out.println("\n=== ВЫБЕРИТЕ ВАРИАНТ ===");
        System.out.println("1 - Добавить товары в корзину");
        System.out.println("2 - Вернуться к списку каталогов");
    }

    public void showPhonesCatalog(){

        Products[] Phones = rep.getPhones();

        for (int i=0;i<Phones.length;i++){
            System.out.println((Phones[i]).toString());
            (Phones[i]).description();
            System.out.println("-".repeat(80));
        }
        };

    public void showMonitorCatalog(){

        Products[] Monitors = rep.getMonitors();

        for (int i=0;i<Monitors.length;i++){
            System.out.println(Monitors[i].toString());
            (Monitors[i]).description();
            System.out.println("-".repeat(80));
        }
    };
}



