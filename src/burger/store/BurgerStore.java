package burger.store;

import burger.product.Burger;
import burger.general.BurgerType;

public abstract class BurgerStore {
    public final Burger orderBurger(BurgerType type){
        Burger burger = createBurger(type);
        burger.prepare();
        burger.cook();
        burger.pack();
        return burger;
    }
    protected abstract Burger createBurger(BurgerType type);
}
