package presenter;

import model.Perfume;
import java.util.List;

public interface ISearchGUI {
    int getStoreID();
    String getProducerName();
    boolean getAvailability();
    String getPerfumeName();

    void setPerfumeList(List<Perfume> perfumes);
    void setStoreList(List<String> stores);
    void showMessage(String message);
}