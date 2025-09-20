package burger.store;

import burger.general.BurgerType;
import burger.ingredient.factory.BurgerIngredientFactory;
import burger.ingredient.factory.ClassicIngredientFactory;
import burger.product.Burger;
import burger.product.CheeseBurger;
import burger.product.VeganBurger;

public final class ClassicBurgerStore extends BurgerStore {
    private final BurgerIngredientFactory factory = new ClassicIngredientFactory();

    @Override
    protected Burger createBurger(BurgerType type) {
        switch (type) {
            case CHEESE: return new CheeseBurger(factory);
            case VEGAN: return new VeganBurger(factory);
            default:
                throw new IllegalArgumentException("There is no such a burger: " + type);
        }
    }
}
