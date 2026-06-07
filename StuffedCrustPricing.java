public class StuffedCrustPricing implements IPricingStrategy {
    @Override
    public int calculatePrice(int size) {
        return size * 3;
    }
}
