package Task4_2.Clothess;

import Task4_2.Clothes;
import Task4_2.MenClothing;
import Task4_2.Size;

public class Tie extends Clothes implements MenClothing{

    public Tie(Size size, double cost, String color) {
        super(size, cost, color);
    }

    @Override
    public void dressMan() {
        System.out.println("Одеваем мужчину в галстук");
    }
}
