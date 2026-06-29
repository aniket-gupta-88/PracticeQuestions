import java.util.Collections;
import java.util.List;

public final class Item {
    private final String itemName;
    private final int quantity;
    private final double price;
    private final List<String> customizations;

    public Item(String itemName, int quantity, double price, List<String> customizations){
        this.itemName = itemName;
        this.quantity = quantity;
        this.price = price;

        this.customizations = customizations != null ? List.copyOf(customizations) : Collections.emptyList();
    }

    public String getItemName() {
        return itemName;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public List<String> getCustomizations() {
        return customizations;
    }

    public double getTotalItemPrice(){
        return this.price * this.quantity;
    }
}