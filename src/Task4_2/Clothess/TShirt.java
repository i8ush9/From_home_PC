package Task4_2.Clothess;

import Task4_2.Clothes;
import Task4_2.MenClothing;
import Task4_2.WomenClothing;
import Task4_2.Size;

public class TShirt extends Clothes implements MenClothing, WomenClothing {

    public TShirt(Size size, double cost, String color) {
        super(size, cost, color);
    }

    @Override
        public void dressWomen() {
            System.out.println("Одеваем мужчину в футболку");
        }

        @Override
        public void dressMan() {
            System.out.println("Одеваем женщину в футболку");
        }
}
