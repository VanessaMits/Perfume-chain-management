package presenter;

import model.Perfume;
import model.repository.IPerfumeRepository;

import java.util.List;

public class PerfumePresenter {

    private IPerfumeGUI view;
    private IPerfumeRepository repository;

    public PerfumePresenter(IPerfumeGUI view, IPerfumeRepository repository) {
        this.view = view;
        this.repository = repository;
    }

    public void addPerfume() {
        try {
            Perfume perfume = new Perfume(
                    0,
                    view.getPerfumeName(),
                    view.getProducerName(),
                    view.getPrice(),
                    view.getQuantityML(),
                    view.getImagePath()
            );


            int storeID = view.getStoreID();
            int stock = view.getStock();
            boolean available = view.isAvailable();


            int perfumeID = repository.addPerfume(perfume, storeID, stock, available);

            if (perfumeID != -1) {
                view.showMessage("Perfume added successfully and linked to store!");
                loadPerfumes();
            } else {
                view.showMessage("Error adding perfume!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            view.showMessage("Unexpected error while adding perfume!");
        }
    }

    public void updatePerfume() {
        try {
            Perfume perfume = new Perfume(
                    view.getPerfumeID(),
                    view.getPerfumeName(),
                    view.getProducerName(),
                    view.getPrice(),
                    view.getQuantityML(),
                    view.getImagePath()
            );

            boolean success = repository.updatePerfume(perfume);

            if (success) {
                view.showMessage("Perfume updated successfully!");
                loadPerfumes();
            } else {
                view.showMessage("Error updating perfume!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            view.showMessage("Unexpected error while updating perfume!");
        }
    }

    public void deletePerfume() {
        try {
            int id = view.getPerfumeID();
            boolean success = repository.deletePerfume(id);

            if (success) {
                view.showMessage("Perfume deleted successfully!");
                loadPerfumes();
            } else {
                view.showMessage("Error deleting perfume!");
            }

        } catch (Exception e) {
            e.printStackTrace();
            view.showMessage("Unexpected error while deleting perfume!");
        }
    }

    public void loadPerfumes() {
        try {
            List<Perfume> perfumes = repository.getAllPerfumesSortedByName();
            view.setPerfumeList(perfumes);

        } catch (Exception e) {
            e.printStackTrace();
            view.showMessage("Error loading perfumes!");
        }
    }

    public void searchPerfume() {
        try {
            String name = view.getPerfumeName();
            List<Perfume> perfumes = repository.searchPerfumeByName(name);
            view.setPerfumeList(perfumes);

        } catch (Exception e) {
            e.printStackTrace();
            view.showMessage("Error searching perfume!");
        }
    }
}
