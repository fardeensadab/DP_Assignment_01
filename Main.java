import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int size = 10;

        System.out.println("Plain Thin-Crust Pizza");
        IPizzaOrder plain = PizzaFactory.createPizza("thin", new ArrayList<>());
        plain.serve(size);

        System.out.println("Stuffed-Crust Pizza with cheese and mushroom");
        List<String> toppings = Arrays.asList("cheese", "mushroom");
        IPizzaOrder loaded = PizzaFactory.createPizza("stuffed", toppings);
        loaded.serve(size);
    }
}
