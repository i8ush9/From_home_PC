package Task_4_3;

public abstract class Products implements Description {
    private final Type type;
    private final double price;
    private final String model;
    private final String brand;

    public Products(Type type, double price, String model, String brand) {
        this.type = type;
        this.price = price;
        this.model = model;
        this.brand = brand;
    }


    // Обычные методы
    public Type getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }


    public static class Phone extends Products implements Description {

        private final int mah;

        public Phone(Type type, double price, String model, String brand, int mah) {
            super(type, price, model, brand);
            this.mah = mah;
        }

        public int getMah() {
            return mah;
        }

        @Override
        public void description() {
            System.out.println("Это телефон бренда " + getBrand() + " модели " + getModel() + " стоимостью " + getPrice() + " $");

        }

        @Override
        public String toString() {
            return String.format(
                    "Тип: %s\nМодель: %s\nПроизводитель: %s\nЦена: $%.2f\nЕмкость аккумулятора: %d mAh",
                    getType(), getModel(), getBrand(), getPrice(), getMah()
            );
        }


    }

    public static class Monitor extends Products implements Description {

        private final int hz;

        public Monitor(Type type, double price, String model, String brand, int hz) {
            super(type, price, model, brand);
            this.hz = hz;
        }

        public int getHz() {
            return hz;
        }

        public void description() {
            System.out.println("Это монитор бренда " + getBrand() + " модели " + getModel() + " стоимостью " + getPrice() + " $"+ " и имеет герцовку - " + getHz());
        }

        @Override
        public String toString() {
            return String.format(
                    "Тип: %s\nМодель: %s\nПроизводитель: %s\nЦена: $%.2f\nГерцовка: %d mAh",
                    getType(), getModel(), getBrand(), getPrice(), getHz()
            );
        }
    }
}
