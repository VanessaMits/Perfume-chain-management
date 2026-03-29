package model;

public class StoreInventory {
    private int inventoryID;
    private int storeID;
    private int perfumeID;
    private int stock;
    private boolean available;

    public StoreInventory() {
    }

    public StoreInventory(int inventoryID, int storeID, int perfumeID, int stock, boolean available) {
        this.inventoryID = inventoryID;
        this.storeID = storeID;
        this.perfumeID = perfumeID;
        this.stock = stock;
        this.available = available;
    }

    public int getInventoryID() {
        return inventoryID;
    }

    public void setInventoryID(int inventoryID) {
        this.inventoryID = inventoryID;
    }

    public int getStoreID() {
        return storeID;
    }

    public void setStoreID(int storeID) {
        this.storeID = storeID;
    }

    public int getPerfumeID() {
        return perfumeID;
    }

    public void setPerfumeID(int perfumeID) {
        this.perfumeID = perfumeID;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}