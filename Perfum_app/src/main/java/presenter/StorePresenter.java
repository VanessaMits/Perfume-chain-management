package presenter;

import model.PerfumeStore;
import model.repository.IStoreRepository;

import java.util.List;

public class StorePresenter {

    private IStoreGUI view;
    private IStoreRepository repository;

    public StorePresenter(IStoreGUI view, IStoreRepository repository) {
        this.view = view;
        this.repository = repository;
    }

    public void addStore() {
        try {
            PerfumeStore store = new PerfumeStore(
                    0,
                    view.getStoreName(),
                    view.getCity(),
                    view.getAddress(),
                    view.getPhone()
            );

            boolean success = repository.addStore(store);

            if (success) {
                view.showMessage("Store added successfully!");
                loadStores();
            } else {
                view.showMessage("Error adding store!");
            }

        } catch (Exception e) {
            view.showMessage("Error adding store!");
        }
    }

    public void updateStore() {
        try {
            PerfumeStore store = new PerfumeStore(
                    view.getStoreID(),
                    view.getStoreName(),
                    view.getCity(),
                    view.getAddress(),
                    view.getPhone()
            );

            boolean success = repository.updateStore(store);

            if (success) {
                view.showMessage("Store updated successfully!");
                loadStores();
            } else {
                view.showMessage("Error updating store!");
            }

        } catch (Exception e) {
            view.showMessage("Error updating store!");
        }
    }

    public void deleteStore() {
        try {
            int id = view.getStoreID();
            boolean success = repository.deleteStore(id);

            if (success) {
                view.showMessage("Store deleted successfully!");
                loadStores();
            } else {
                view.showMessage("Error deleting store!");
            }

        } catch (Exception e) {
            view.showMessage("Error deleting store!");
        }
    }

    public void loadStores() {
        try {
            List<PerfumeStore> stores = repository.getAllStores();
            view.setStoreList(stores);

        } catch (Exception e) {
            view.showMessage("Error loading stores!");
        }
    }
}