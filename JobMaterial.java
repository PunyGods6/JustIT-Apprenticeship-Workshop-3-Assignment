public class JobMaterial {
    private InventoryItem item;
    private int requiredQty;
    private int consumedQty;

    public JobMaterial(InventoryItem item, int requiredQty, int consumedQty) {
        this.item = item;
        this.requiredQty = requiredQty;
        this.consumedQty = consumedQty;
    }

    public InventoryItem getItem() { 
        return item; 
    }
    public int getRequiredQty() { 
        return requiredQty; 
    }
    public int getConsumedQty() { 
        return consumedQty; 
    }

    public void adjustConsumed(int qtyDelta) {
        int next = consumedQty + qtyDelta;
        if (next < 0) {
            next = 0;
        }
        if (next > requiredQty) {
            next = requiredQty;
        }
        consumedQty = next;
    }

    public void consumeFromInventory() {
        item.consume(consumedQty);
    }
}
