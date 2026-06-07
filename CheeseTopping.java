public class CheeseTopping extends ToppingDecorator {
    public CheeseTopping(IPizzaOrder pizza) {
        super(pizza);
    }

    @Override
    public void serve(int size) {
        super.serve(size);
        System.out.println("Extra cheese added (+$2)");
    }
}
