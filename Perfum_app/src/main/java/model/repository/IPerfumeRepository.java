package model.repository;

import model.Perfume;
import java.util.List;

public interface IPerfumeRepository {


    int addPerfume(Perfume perfume, int storeID, int stock, boolean available);
    int addPerfume(Perfume perfume);
    boolean updatePerfume(Perfume perfume);
    boolean deletePerfume(int perfumeID);
    List<Perfume> getAllPerfumesSortedByName();
    List<Perfume> searchPerfumeByName(String name);
}