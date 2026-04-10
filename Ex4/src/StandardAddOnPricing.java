import java.util.*;

public class StandardAddOnPricing implements AddOnPricingStrategy {
    private final Map<AddOn, Double> prices;

    public StandardAddOnPricing() {
        prices = new EnumMap<>(AddOn.class);
        prices.put(AddOn.MESS, 1000.0);
        prices.put(AddOn.LAUNDRY, 500.0);
        prices.put(AddOn.GYM, 300.0);
    }

    @Override
    public double getPrice(AddOn addOn) {
        return prices.getOrDefault(addOn, 0.0);
    }
}
