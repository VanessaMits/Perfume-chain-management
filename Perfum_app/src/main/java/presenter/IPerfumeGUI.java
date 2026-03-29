package presenter;

import model.Perfume;
import java.util.List;

public interface IPerfumeGUI {
    int getPerfumeID();
    String getPerfumeName();
    String getProducerName();
    double getPrice();
    int getQuantityML();
    String getImagePath();

    int getStoreID();
    int getStock();
    boolean isAvailable();

    void setPerfumeList(List<Perfume> perfumes);
    void showMessage(String message);
}