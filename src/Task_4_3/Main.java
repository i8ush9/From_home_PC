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

        mm.start();
    }
}