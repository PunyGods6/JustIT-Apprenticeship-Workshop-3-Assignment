public class InventoryItem {
    private String sku;
    private String name;
    private String location;
    private int quantity;
    private int quantityMax;
    private int reorderThreshold;

    public InventoryItem(String sku, String name, String location, int quantity, int quantityMax, int reorderThreshold) {
        this.sku = sku;
        this.name = name;
        this.location = location;
        this.quantity = quantity;
        this.quantityMax = quantityMax;
        this.reorderThreshold = reorderThreshold;
    }

    public String getSku() { 
        return sku; 
    }
    public String getName() { 
        return name; 
    }
    public String getLocation() { 
        return location; 
    }

    public int itemQuantity() {
        return quantity;
    }

    public int reorderThreshold() {
        return reorderThreshold;
    }

    public void consume(int quantityToConsume) {
        if (quantityToConsume < 0) {
            return;
        }

        if (quantityToConsume > quantity) {
            quantityToConsume = quantity;
        }
        
        quantity = quantity - quantityToConsume;
    }
}

