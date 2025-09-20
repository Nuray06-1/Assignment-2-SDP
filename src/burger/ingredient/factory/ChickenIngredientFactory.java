package burger.ingredient.factory;

import burger.ingredient.Bun;
import burger.ingredient.Meat;
import burger.ingredient.Cheese;
import burger.ingredient.Sauce;

import burger.ingredient.chicken.RiceBun;
import burger.ingredient.chicken.ChickenMeat;
import burger.ingredient.chicken.SwissCheese;
import burger.ingredient.chicken.MayoSauce;

public final class ChickenIngredientFactory implements BurgerIngredientFactory{
    @Override
    public Bun createBun(){
        return new RiceBun();
    }@Override
    public Meat createMeat(){
        return new ChickenMeat();
    }@Override
    public Cheese createCheese(){
        return new SwissCheese();
    }@Override
    public Sauce createSauce(){
        return new MayoSauce();
    }

}
