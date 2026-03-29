package model.repository;

import model.PerfumeStore;
import java.util.List;

public interface IStoreRepository {
    boolean addStore(PerfumeStore store);
    boolean updateStore(PerfumeStore store);
    boolean deleteStore(int storeID);
    List<PerfumeStore> getAllStores();
}