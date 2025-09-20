package burger.store;

import burger.general.BurgerType;
import burger.ingredient.factory.BurgerIngredientFactory;
import burger.ingredient.factory.VeganIngredientFactory;
import burger.product.Burger;
import burger.product.VeganBurger;

public final class VeganBurgerStore extends BurgerStore {
    private final BurgerIngredientFactory factory = new VeganIngredientFactory();

    @Override
    protected Burger createBurger(BurgerType type) {
        switch (type) {
            case CHEESE:
            case VEGAN: return new VeganBurger(factory);
            case CHICKEN:
            default:
                throw new IllegalArgumentException("There is no such a burger: " + type);
        }
    }
}

