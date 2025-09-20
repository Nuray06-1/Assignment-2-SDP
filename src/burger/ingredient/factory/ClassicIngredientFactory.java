package burger.ingredient.factory;

import burger.ingredient.Bun;
import burger.ingredient.Meat;
import burger.ingredient.Cheese;
import burger.ingredient.Sauce;

import burger.ingredient.classic.SesameBun;
import burger.ingredient.classic.BeefMeat;
import burger.ingredient.classic.CheddarCheese;
import burger.ingredient.classic.Ketchup;

public final class ClassicIngredientFactory implements BurgerIngredientFactory{
    @Override
    public Bun createBun(){
        return new SesameBun();
    }@Override
    public Meat createMeat(){
        return new BeefMeat();
    }@Override
    public Cheese createCheese(){
        return new CheddarCheese();
    }@Override
    public Sauce createSauce(){
        return new Ketchup();
    }
    
}
