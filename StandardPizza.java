public class StandardPizza extends BasePizza {
    public StandardPizza(IPricingStrategy pricingStrategy) {
        super(pricingStrategy);
    }

    @Override
    protected void bake(int price) {
        System.out.println("Baked. Base price: $" + price);
    }
}
