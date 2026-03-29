package model.repository;

import model.Perfume;
import java.util.List;

public interface IInventoryRepository {
    List<Perfume> getPerfumesByStore(int storeID);
    List<Perfume> filterByProducer(int storeID, String producerName);
    List<Perfume> filterByAvailability(int storeID, boolean available);
    List<String> getStoresWherePerfumeAvailable(String perfumeName);
}