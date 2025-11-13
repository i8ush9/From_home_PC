package Task_4_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Ввдите Ник:");
        String nik = sc.nextLine();

        System.out.println("Ввдите Проль:");
        String Password = sc.nextLine();

        User me = new User(nik, Password);

        System.out.println(me.getNik());
        System.out.println(me.getPassword());

        MenuManager mm = new MenuManager();
        BasketManager bm = new BasketManager();

        boolean sost = true;

        while (sost) {

            mm.showCatalogs();
            int catalog = sc.nextInt();

            switch (catalog) {
                case 1:
                    mm.showPhonesCatalog();
                    break;

                case 2:
                    mm.showMonitorCatalog();
                    break;

                case 3:
                    System.out.println("До свидания!");
                    return;

                default:
                    System.out.println("Неверный выбор!");
                    continue;
            }
            mm.showOptions();
            int menuAns =sc.nextInt();
            switch (menuAns) {
                case 1:
                    bm.choseAddItem();
                    continue;

                case 2:
                    continue;

                default:
                    System.out.println("Неверный выбор!");
                    break;
            }
        }
    }
}