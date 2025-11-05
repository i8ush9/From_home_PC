package Task4_2;

import Task4_2.Clothess.Tie;
import Task4_2.Clothess.Skirt;
import Task4_2.Clothess.TShirt;
import Task4_2.Clothess.Pants;


public class Main {
    public static void main(String[] args){

        Tie die = new Tie(Size.XXS,12.0,"Green");
        Skirt skvirt = new Skirt(Size.XS,12.0,"Green");
        TShirt tshit = new TShirt(Size.M,12.0,"Green");
        Pants pamps = new Pants(Size.L,12.0,"Green");

        Clothes[] clothesArray = new Clothes[4];

        clothesArray[0] = die;
        clothesArray[1] = skvirt;
        clothesArray[2] = tshit;
        clothesArray[3] = pamps;

        for (int i = 0; i < clothesArray.length; i++) {
            System.out.println(clothesArray[i]);
        }

        Atelier atelier = new Atelier();  // Создаем ателье
        atelier.dressWomen(clothesArray); // Показываем женскую одежду
        atelier.dressMan(clothesArray);
    }
}
