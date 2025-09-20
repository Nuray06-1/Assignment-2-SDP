package burger.product;

import burger.ingredient.factory.BurgerIngredientFactory;
public final class CheeseBurger extends AbstractBurger{
    private final BurgerIngredientFactory factory;

    public CheeseBurger(BurgerIngredientFactory factory){
        this.factory = factory;
        this.name = "Cheese Burger";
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
