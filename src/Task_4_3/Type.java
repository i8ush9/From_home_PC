package Task_4_3;

public enum Type {
    COMPUTER("Компьютер"),
    HEADPHONES("Наушники"),
    MONITOR("Монитор"),
    PHONE("Телефон"),
    KEYBOARD("Клавиатура"),
    MOUSE("Мышь"),
    SPEAKERS("Колонки");

    private final String typeName;

    Type(String typeName) {
        this.typeName = typeName;
    }

    public String getTypeName() {
        return typeName;
    }

    @Override
    public String toString() {
        return typeName;
    }
}