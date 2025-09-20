package burger;

import burger.general.BurgerType;
import burger.product.Burger;
import burger.store.BurgerStore;
import burger.store.ClassicBurgerStore;
import burger.store.ChickenBurgerStore;
import burger.store.VeganBurgerStore;

public final class Main {
    public static void main(String[] args) {
        BurgerStore classic = new ClassicBurgerStore();
        System.out.println("Classic store");
        try {
            Burger c1 = classic.orderBurger(BurgerType.CHEESE);
            System.out.println("Done: " + c1.getName());
            Burger c2 = classic.orderBurger(BurgerType.VEGAN);
            System.out.println("Done: " + c2.getName());
            classic.orderBurger(BurgerType.CHICKEN);
        } catch (IllegalArgumentException ex) {
            System.out.println("Notice: " + ex.getMessage());
        }
        BurgerStore chicken = new ChickenBurgerStore();
        System.out.println("Chicken store");
        Burger ch1 = chicken.orderBurger(BurgerType.CHEESE);
        System.out.println("Done: " + ch1.getName());
        Burger ch2 = chicken.orderBurger(BurgerType.CHICKEN);
        System.out.println("Done: " + ch2.getName());

        BurgerStore vegan = new VeganBurgerStore();
        System.out.println("Vegan store");
        Burger v1 = vegan.orderBurger(BurgerType.VEGAN);
        System.out.println("Done: " + v1.getName());
        try {
            vegan.orderBurger(BurgerType.CHICKEN);
        } catch (IllegalArgumentException ex) {
            System.out.println("Notice: " + ex.getMessage());
        }
    }
}
