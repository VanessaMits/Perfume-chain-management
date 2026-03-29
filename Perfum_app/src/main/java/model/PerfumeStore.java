package model;

public class PerfumeStore {
    private int storeID;
    private String storeName;
    private String city;
    private String address;
    private String phone;

    public PerfumeStore() {
    }

    public PerfumeStore(int storeID, String storeName, String city, String address, String phone) {
        this.storeID = storeID;
        this.storeName = storeName;
        this.city = city;
        this.address = address;
        this.phone = phone;
    }

    public int getStoreID() {
        return storeID;
    }

    public void setStoreID(int storeID) {
        this.storeID = storeID;
    }

    public String getStoreName() {
        return storeName;
    }

    public void setStoreName(String storeName) {
        this.storeName = storeName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}