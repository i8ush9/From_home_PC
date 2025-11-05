package Task4_2.Clothess;

import Task4_2.Clothes;
import Task4_2.WomenClothing;
import Task4_2.Size;

public class Skirt extends Clothes implements WomenClothing{

    public Skirt(Size size, double cost, String color) {
        super(size, cost, color);

    }

    @Override
    public void dressWomen() {
        System.out.println("Одеваем женщину в юбку");
    }
}
