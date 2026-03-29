package model;

public class Perfume {
    private int perfumeID;
    private String perfumeName;
    private String producerName;
    private double price;
    private int quantityML;
    private String imagePath;

    // 👇 These three fields are for store display only, not persisted directly
    private String storeName;
    private int stock;
    private boolean available;

    public Perfume() {}

    public Perfume(int perfumeID, String perfumeName, String producerName,
                   double price, int quantityML, String imagePath) {
        this.perfumeID = perfumeID;
        this.perfumeName = perfumeName;
        this.producerName = producerName;
        this.price = price;
        this.quantityML = quantityML;
        this.imagePath = imagePath;
    }

    // ---- Standard Getters/Setters ----
    public int getPerfumeID() { return perfumeID; }
    public void setPerfumeID(int perfumeID) { this.perfumeID = perfumeID; }

    public String getPerfumeName() { return perfumeName; }
    public void setPerfumeName(String perfumeName) { this.perfumeName = perfumeName; }

    public String getProducerName() { return producerName; }
    public void setProducerName(String producerName) { this.producerName = producerName; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getQuantityML() { return quantityML; }
    public void setQuantityML(int quantityML) { this.quantityML = quantityML; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    // ---- Extra Getters/Setters for store info ----
    public String getStoreName() { return storeName; }
    public void setStoreName(String storeName) { this.storeName = storeName; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
