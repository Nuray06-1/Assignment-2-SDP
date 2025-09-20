package burger.ingredient.factory;

import burger.ingredient.Bun;
import burger.ingredient.Meat;
import burger.ingredient.Cheese;
import burger.ingredient.Sauce;

public interface BurgerIngredientFactory {
    Bun createBun();
    Meat createMeat();
    Cheese createCheese();
    Sauce createSauce();
}
