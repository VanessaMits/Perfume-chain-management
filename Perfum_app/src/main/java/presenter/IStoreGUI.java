package presenter;

import model.PerfumeStore;
import java.util.List;

public interface IStoreGUI {
    int getStoreID();
    String getStoreName();
    String getCity();
    String getAddress();
    String getPhone();

    void setStoreList(List<PerfumeStore> stores);
    void showMessage(String message);
}