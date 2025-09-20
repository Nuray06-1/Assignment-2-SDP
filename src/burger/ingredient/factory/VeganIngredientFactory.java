package burger.ingredient.factory;

import burger.ingredient.Bun;
import burger.ingredient.Meat;
import burger.ingredient.Cheese;
import burger.ingredient.Sauce;

import burger.ingredient.vegan.BlackBun;
import burger.ingredient.vegan.VeganMeat;
import burger.ingredient.vegan.VeganCheese;
import burger.ingredient.vegan.VeganSauce;

public final class VeganIngredientFactory implements BurgerIngredientFactory{
    @Override
    public Bun createBun(){
        return new BlackBun(); 
    }@Override
    public Meat createMeat(){
        return new VeganMeat();
    }@Override
    public Cheese createCheese(){
        return new VeganCheese();
    }@Override
    public Sauce createSauce(){
        return new VeganSauce();
    }
}
