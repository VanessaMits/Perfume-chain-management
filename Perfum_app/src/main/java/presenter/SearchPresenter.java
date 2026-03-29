package presenter;

import model.Perfume;
import model.repository.IInventoryRepository;

import java.util.List;

public class SearchPresenter {

    private ISearchGUI view;
    private IInventoryRepository repository;

    public SearchPresenter(ISearchGUI view, IInventoryRepository repository) {
        this.view = view;
        this.repository = repository;
    }

    public void loadPerfumesByStore() {
        try {
            int storeID = view.getStoreID();
            List<Perfume> perfumes = repository.getPerfumesByStore(storeID);
            view.setPerfumeList(perfumes);

            if (perfumes.isEmpty()) {
                view.showMessage("No perfumes found for this store.");
            }
        } catch (Exception e) {
            view.showMessage("Error loading perfumes by store!");
        }
    }

    public void filterByProducer() {
        try {
            int storeID = view.getStoreID();
            String producerName = view.getProducerName();

            List<Perfume> perfumes = repository.filterByProducer(storeID, producerName);
            view.setPerfumeList(perfumes);

            if (perfumes.isEmpty()) {
                view.showMessage("No perfumes found for this producer.");
            }
        } catch (Exception e) {
            view.showMessage("Error filtering by producer!");
        }
    }

    public void filterByAvailability() {
        try {
            int storeID = view.getStoreID();
            boolean available = view.getAvailability();

            List<Perfume> perfumes = repository.filterByAvailability(storeID, available);
            view.setPerfumeList(perfumes);

            if (perfumes.isEmpty()) {
                view.showMessage("No perfumes found for this availability.");
            }
        } catch (Exception e) {
            view.showMessage("Error filtering by availability!");
        }
    }

    public void searchPerfumeAndStores() {
        try {
            String perfumeName = view.getPerfumeName();
            List<String> stores = repository.getStoresWherePerfumeAvailable(perfumeName);
            view.setStoreList(stores);

            if (stores.isEmpty()) {
                view.showMessage("No stores found for this perfume.");
            }
        } catch (Exception e) {
            view.showMessage("Error searching perfume!");
        }
    }
}