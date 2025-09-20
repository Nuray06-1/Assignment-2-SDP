package burger.product;

import burger.ingredient.factory.BurgerIngredientFactory;

public final class VeganBurger extends AbstractBurger{
    private final BurgerIngredientFactory factory;

    public VeganBurger(BurgerIngredientFactory factory){
        this.factory = factory;
        this.name = "Vegan Burger";
    }

    public void prepare(){
        System.out.println("Preparing: " + name);
        bun = factory.createBun();
        meat = factory.createMeat();
        cheese = factory.createCheese();
        sauce = factory.createSauce();
        System.out.println(getName());
    }
}
