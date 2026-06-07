import java.util.List;

public class PizzaFactory {
    public static IPizzaOrder createPizza(String crust, List<String> toppings) {
        // 1. Choose the pricing Strategy
        IPricingStrategy pricing;
        if (crust.equalsIgnoreCase("stuffed")) {
            pricing = new StuffedCrustPricing();
        } else {
            pricing = new ThinCrustPricing();
        }

        // 2. Build the base pizza (Template product)
        IPizzaOrder pizza = new StandardPizza(pricing);

        // 3. Stack the topping Decorators
        if (toppings != null) {
            for (String topping : toppings) {
                if (topping.equalsIgnoreCase("cheese")) {
                    pizza = new CheeseTopping(pizza);
                } else if (topping.equalsIgnoreCase("mushroom")) {
                    pizza = new MushroomTopping(pizza);
                }
            }
        }

        return pizza;
    }
}
