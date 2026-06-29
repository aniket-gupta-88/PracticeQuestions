import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class PaymentFactory {

    private static final Map<String, Supplier<Payment>> registry = new HashMap<>();

    static {
        registry.put("STRIPE", StripePayment::new);
        registry.put("RAZORPAY", RazorpayPayment::new);
        registry.put("PAYPAL", PaypalPayment::new);
    }

    public static void registerProvider(String providerName, Supplier<Payment> supplier){
        if(providerName != null && supplier != null){
            registry.put(providerName.toUpperCase(), supplier);
        }
    }

    public static Payment create(String provider, double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Transaction Rejected: Payment amount must be strictly positive.");
        }
        if(provider == null || !registry.containsKey(provider.toUpperCase())){
            throw new IllegalArgumentException("Integration Error: Unsupported provider identifier [" + provider + "]");
        }

        return registry.get(provider.toUpperCase()).get();
    }

}