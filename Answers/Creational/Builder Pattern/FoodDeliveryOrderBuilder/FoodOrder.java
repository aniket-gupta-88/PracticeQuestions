import java.util.*;

public final class FoodOrder {

    private final String orderId;
    private final String customerName;
    private final String restaurantName;
    private final String deliveryAddress;

    // Optional fields
    private final String couponCode;
    private final boolean giftWrap;
    private final String specialInstructions;
    private final String deliveryTime;
    private final double tipAmount;
    private final boolean contactlessDelivery;
    private final boolean priorityDelivery;

    // Dynamic Lists & Calculated values
    private final List<Item> items;
    private final double totalBill;

    // Private constructor: Accessible ONLY via the Builder
    private FoodOrder(FoodOrderBuilder builder) {
        this.orderId = builder.orderId;
        this.customerName = builder.customerName;
        this.restaurantName = builder.restaurantName;
        this.deliveryAddress = builder.deliveryAddress;
        this.couponCode = builder.couponCode;
        this.giftWrap = builder.giftWrap;
        this.specialInstructions = builder.specialInstructions;
        this.deliveryTime = builder.deliveryTime;
        this.tipAmount = builder.tipAmount;
        this.contactlessDelivery = builder.contactlessDelivery;
        this.priorityDelivery = builder.priorityDelivery;

        // Defensive copy of items to seal immutability
        this.items = List.copyOf(builder.items);
        this.totalBill = builder.calculatedTotal;
    }

    // Getters only (No Setters to enforce immutability)
    public String getOrderId() { return orderId; }
    public String getCustomerName() { return customerName; }
    public String getRestaurantName() { return restaurantName; }
    public String getDeliveryAddress() { return deliveryAddress; }
    public String getCouponCode() { return couponCode; }
    public boolean isGiftWrap() { return giftWrap; }
    public String getSpecialInstructions() { return specialInstructions; }
    public String getDeliveryTime() { return deliveryTime; }
    public double getTipAmount() { return tipAmount; }
    public boolean isContactlessDelivery() { return contactlessDelivery; }
    public boolean isPriorityDelivery() { return priorityDelivery; }
    public List<Item> getItems() { return items; }
    public double getTotalBill() { return totalBill; }

    public static FoodOrderBuilder builder(String customerName, String restaurantName, String deliveryAddress){
        return new FoodOrderBuilder(customerName, restaurantName, deliveryAddress);
    }

    public static class FoodOrderBuilder {
        private final String orderId; // Auto-generated
        private final String customerName;
        private final String restaurantName;
        private final String deliveryAddress;

        private String couponCode;
        private boolean giftWrap;
        private String specialInstructions;
        private String deliveryTime;
        private double tipAmount = 0.0;
        private boolean contactlessDelivery;
        private boolean priorityDelivery;

        private final List<Item> items = new ArrayList<>();
        private double calculatedTotal = 0.0;

        // Builder constructor enforces mandatory fields right away
        public FoodOrderBuilder(String customerName, String restaurantName, String deliveryAddress) {
            this.orderId = UUID.randomUUID().toString();
            this.customerName = customerName;
            this.restaurantName = restaurantName;
            this.deliveryAddress = deliveryAddress;
        }

        public FoodOrderBuilder addItem(Item item){
            if(item != null){
                this.items.add(item);
                this.calculatedTotal += item.getTotalItemPrice();
            }
            return this;
        }

        public FoodOrderBuilder priorityDelivery(boolean priorityDelivery){
            this.priorityDelivery = priorityDelivery;
            if(priorityDelivery){
                this.calculatedTotal += 25.0;
            }
            return this;
        }

        public FoodOrder build(){
            this.calculatedTotal += this.tipAmount;

            if(customerName == null || customerName.strip().isEmpty()){
                throw new IllegalStateException("Validation Failed: Customer name cannot be empty. ");
            }
            if (items.isEmpty()) {
                throw new IllegalStateException("Validation Failed: An order must contain at least one item.");
            }
            if (tipAmount < 0) {
                throw new IllegalArgumentException("Validation Failed: Tip amount cannot be negative.");
            }
            if (calculatedTotal <= 0) {
                throw new IllegalStateException("Validation Failed: Total order bill must be greater than 0.");
            }

            return new FoodOrder(this); // Called Original Food with builder object
        }
    }

}