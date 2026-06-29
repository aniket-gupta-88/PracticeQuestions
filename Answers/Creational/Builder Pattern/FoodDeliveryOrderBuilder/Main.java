import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create individual item entries
        Item burger = new Item("Gourmet Cheese Burger", 2, 120.0, List.of("Extra Cheese", "No Onions"));
        Item fries = new Item("Peri Peri Fries", 1, 90.0, List.of());

        // Construct fluent order execution chain
        FoodOrder order = FoodOrder.builder("Aniket", "Dominos", "Mumbai, India")
                .addItem(burger)
                .addItem(fries)
//                .coupon("SAVE50")
//                .tip(40.0)
                .priorityDelivery(true)
//                .contactlessDelivery(true)
                .build();

        // Print final receipt metrics
        System.out.println("Order Processed Successfully!");
        System.out.println("Order ID: " + order.getOrderId());
        System.out.println("Customer: " + order.getCustomerName());
        System.out.println("Restaurant: " + order.getRestaurantName());
        System.out.println("Items Ordered: " + order.getItems().size());
        System.out.println("Final Bill Calculated: Rs" + order.getTotalBill());
    }
}