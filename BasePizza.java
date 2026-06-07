public abstract class BasePizza implements IPizzaOrder {
    private IPricingStrategy pricingStrategy;

    public BasePizza(IPricingStrategy pricingStrategy) {
        this.pricingStrategy = pricingStrategy;
    }

    @Override
    public final void serve(int size) {
        prepareBase();
        int price = pricingStrategy.calculatePrice(size);
        bake(price);
        finishOrder();
    }

    protected void prepareBase() {
        System.out.println("Dough rolled and sauce added");
    }

    protected abstract void bake(int price);

    protected void finishOrder() {
        System.out.println("Pizza boxed and ready\n");
    }
}
