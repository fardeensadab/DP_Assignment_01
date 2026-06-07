public class MushroomTopping extends ToppingDecorator {
    public MushroomTopping(IPizzaOrder pizza) {
        super(pizza);
    }

    @Override
    public void serve(int size) {
        super.serve(size);
        System.out.println("Mushrooms added (+$3)");
    }
}
