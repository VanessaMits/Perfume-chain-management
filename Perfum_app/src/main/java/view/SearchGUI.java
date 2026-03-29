package view;

import model.Perfume;
import presenter.ISearchGUI;
import presenter.SearchPresenter;
import model.repository.InventoryRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchGUI extends JFrame implements ISearchGUI {

    private SearchPresenter presenter;

    private JTextField txtStoreID;
    private JTextField txtProducerName;
    private JTextField txtPerfumeName;
    private JCheckBox chkAvailable;

    private JButton btnLoadByStore;
    private JButton btnFilterByProducer;
    private JButton btnFilterByAvailability;
    private JButton btnSearchPerfumeStores;

    private JTable perfumeTable;
    private DefaultTableModel perfumeTableModel;

    private JList<String> storeList;
    private DefaultListModel<String> storeListModel;

    public SearchGUI() {
        presenter = new SearchPresenter(this, new InventoryRepository());

        setTitle("Search and Filter");
        setSize(950, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        initLayout();
        initActions();

        setVisible(true);
    }

    private void initComponents() {
        txtStoreID = new JTextField(10);
        txtProducerName = new JTextField(15);
        txtPerfumeName = new JTextField(15);
        chkAvailable = new JCheckBox("Available");

        btnLoadByStore = new JButton("Load by Store");
        btnFilterByProducer = new JButton("Filter by Producer");
        btnFilterByAvailability = new JButton("Filter by Availability");
        btnSearchPerfumeStores = new JButton("Search Perfume Stores");

        perfumeTableModel = new DefaultTableModel();
        perfumeTableModel.setColumnIdentifiers(new Object[]{
                "ID", "Name", "Producer", "Price", "QuantityML", "ImagePath"
        });

        perfumeTable = new JTable(perfumeTableModel);

        storeListModel = new DefaultListModel<>();
        storeList = new JList<>(storeListModel);
    }

    private void initLayout() {
        JPanel inputPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        inputPanel.add(new JLabel("Store ID:"));
        inputPanel.add(txtStoreID);
        inputPanel.add(new JLabel("Producer Name:"));
        inputPanel.add(txtProducerName);
        inputPanel.add(new JLabel("Perfume Name:"));
        inputPanel.add(txtPerfumeName);
        inputPanel.add(new JLabel("Availability:"));
        inputPanel.add(chkAvailable);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        buttonPanel.add(btnLoadByStore);
        buttonPanel.add(btnFilterByProducer);
        buttonPanel.add(btnFilterByAvailability);
        buttonPanel.add(btnSearchPerfumeStores);

        JPanel leftPanel = new JPanel(new BorderLayout(10, 10));
        leftPanel.add(inputPanel, BorderLayout.CENTER);
        leftPanel.add(buttonPanel, BorderLayout.SOUTH);

        JScrollPane perfumeScrollPane = new JScrollPane(perfumeTable);
        JScrollPane storeScrollPane = new JScrollPane(storeList);

        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        centerPanel.add(perfumeScrollPane);
        centerPanel.add(storeScrollPane);

        setLayout(new BorderLayout(10, 10));
        add(leftPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
    }

    private void initActions() {
        btnLoadByStore.addActionListener(e -> presenter.loadPerfumesByStore());
        btnFilterByProducer.addActionListener(e -> presenter.filterByProducer());
        btnFilterByAvailability.addActionListener(e -> presenter.filterByAvailability());
        btnSearchPerfumeStores.addActionListener(e -> presenter.searchPerfumeAndStores());
    }

    @Override
    public int getStoreID() {
        return Integer.parseInt(txtStoreID.getText().trim());
    }

    @Override
    public String getProducerName() {
        return txtProducerName.getText().trim();
    }

    @Override
    public boolean getAvailability() {
        return chkAvailable.isSelected();
    }

    @Override
    public String getPerfumeName() {
        return txtPerfumeName.getText().trim();
    }

    @Override
    public void setPerfumeList(List<Perfume> perfumes) {
        perfumeTableModel.setRowCount(0);

        for (Perfume perfume : perfumes) {
            perfumeTableModel.addRow(new Object[]{
                    perfume.getPerfumeID(),
                    perfume.getPerfumeName(),
                    perfume.getProducerName(),
                    perfume.getPrice(),
                    perfume.getQuantityML(),
                    perfume.getImagePath()
            });
        }
    }

    @Override
    public void setStoreList(List<String> stores) {
        storeListModel.clear();

        for (String store : stores) {
            storeListModel.addElement(store);
        }
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}