package burger.product;

import burger.ingredient.Bun;
import burger.ingredient.Meat;
import burger.ingredient.Cheese;
import burger.ingredient.Sauce;

public abstract class AbstractBurger implements Burger{
    protected String name;

    protected Bun bun;
    protected Meat meat;
    protected Cheese cheese;
    protected Sauce sauce;

    public final String getName(){
        return name;
    }
    public void cook(){
        System.out.println("Cooking");
    }public void pack(){
        System.out.println("Packing");
    }
}
