public abstract class ToppingDecorator implements IPizzaOrder {
    protected IPizzaOrder wrappedPizza;

    public ToppingDecorator(IPizzaOrder pizza) {
        this.wrappedPizza = pizza;
    }

    @Override
    public void serve(int size) {
        wrappedPizza.serve(size);
    }
}
