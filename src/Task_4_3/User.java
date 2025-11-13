package Task_4_3;

public class User {
    String nik;
    String password;

    public User(String nik, String password) {
        this.nik = nik;
        this.password = password;
    }

    public String getNik() {
        System.out.println("Имя пользователя: ");
        return nik;

    }

    public String getPassword() {
        System.out.println("Пароль: ");
        return password;
    }
}
