package view;

import model.Perfume;
import presenter.IPerfumeGUI;
import presenter.PerfumePresenter;
import model.repository.PerfumeRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PerfumeGUI extends JFrame implements IPerfumeGUI {

    private PerfumePresenter presenter;

    private JTextField txtPerfumeID;
    private JTextField txtPerfumeName;
    private JTextField txtProducerName;
    private JTextField txtPrice;
    private JTextField txtQuantityML;
    private JTextField txtImagePath;

    private JTextField txtStoreID;
    private JTextField txtStock;
    private JCheckBox chkAvailable;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnLoadAll;

    private JTable perfumeTable;
    private DefaultTableModel tableModel;

    private JLabel imageLabel;

    public PerfumeGUI() {
        presenter = new PerfumePresenter(this, new PerfumeRepository());

        setTitle("Perfume App");
        setSize(1000, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        initLayout();
        initActions();

        presenter.loadPerfumes();

        setVisible(true);
    }

    private void initComponents() {
        txtPerfumeID = new JTextField(10);
        txtPerfumeName = new JTextField(15);
        txtProducerName = new JTextField(15);
        txtPrice = new JTextField(10);
        txtQuantityML = new JTextField(10);
        txtImagePath = new JTextField(20);

        txtStoreID = new JTextField(10);
        txtStock = new JTextField(10);
        chkAvailable = new JCheckBox("Available");

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnLoadAll = new JButton("Show All Perfumes");

        //  ADD new table columns for store data
        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new Object[]{
                "ID", "Name", "Producer", "Price", "QuantityML", "ImagePath",
                "StoreName", "Stock", "Available"
        });

        perfumeTable = new JTable(tableModel);
        perfumeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        imageLabel = new JLabel("No Image", SwingConstants.CENTER);
        imageLabel.setPreferredSize(new Dimension(200, 200));
        imageLabel.setBorder(BorderFactory.createTitledBorder("Perfume Image"));
    }

    private void initLayout() {
        JPanel inputPanel = new JPanel(new GridLayout(9, 2, 5, 5));
        inputPanel.add(new JLabel("Perfume ID:"));
        inputPanel.add(txtPerfumeID);
        inputPanel.add(new JLabel("Perfume Name:"));
        inputPanel.add(txtPerfumeName);
        inputPanel.add(new JLabel("Producer Name:"));
        inputPanel.add(txtProducerName);
        inputPanel.add(new JLabel("Price:"));
        inputPanel.add(txtPrice);
        inputPanel.add(new JLabel("Quantity ML:"));
        inputPanel.add(txtQuantityML);
        inputPanel.add(new JLabel("Image Path:"));
        inputPanel.add(txtImagePath);

        inputPanel.add(new JLabel("Store ID:"));
        inputPanel.add(txtStoreID);
        inputPanel.add(new JLabel("Stock:"));
        inputPanel.add(txtStock);
        inputPanel.add(new JLabel("Available:"));
        inputPanel.add(chkAvailable);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnLoadAll);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(inputPanel, BorderLayout.CENTER);
        leftPanel.add(buttonPanel, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(perfumeTable);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(imageLabel, BorderLayout.SOUTH);

        setLayout(new BorderLayout(10, 10));
        add(leftPanel, BorderLayout.WEST);
        add(centerPanel, BorderLayout.CENTER);
    }

    private void initActions() {
        btnAdd.addActionListener(e -> presenter.addPerfume());
        btnUpdate.addActionListener(e -> presenter.updatePerfume());
        btnDelete.addActionListener(e -> presenter.deletePerfume());
        btnSearch.addActionListener(e -> presenter.searchPerfume());
        btnLoadAll.addActionListener(e -> presenter.loadPerfumes());

        perfumeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && perfumeTable.getSelectedRow() != -1) {
                int row = perfumeTable.getSelectedRow();

                txtPerfumeID.setText(tableModel.getValueAt(row, 0).toString());
                txtPerfumeName.setText(tableModel.getValueAt(row, 1).toString());
                txtProducerName.setText(tableModel.getValueAt(row, 2).toString());
                txtPrice.setText(tableModel.getValueAt(row, 3).toString());
                txtQuantityML.setText(tableModel.getValueAt(row, 4).toString());
                txtImagePath.setText(tableModel.getValueAt(row, 5).toString());

                showImage(tableModel.getValueAt(row, 5).toString());
            }
        });
    }

    private void showImage(String path) {
        try {
            java.net.URL imageUrl = getClass().getClassLoader().getResource(path);

            if (imageUrl == null) {
                imageLabel.setIcon(null);
                imageLabel.setText("Image not found");
                return;
            }

            ImageIcon icon = new ImageIcon(imageUrl);
            Image image = icon.getImage().getScaledInstance(180, 180, Image.SCALE_SMOOTH);

            imageLabel.setIcon(new ImageIcon(image));
            imageLabel.setText("");

        } catch (Exception e) {
            imageLabel.setIcon(null);
            imageLabel.setText("Error loading image");
        }
    }



    @Override
    public int getPerfumeID() {
        String text = txtPerfumeID.getText().trim();
        return text.isEmpty() ? 0 : Integer.parseInt(text);
    }

    @Override
    public String getPerfumeName() { return txtPerfumeName.getText().trim(); }

    @Override
    public String getProducerName() { return txtProducerName.getText().trim(); }

    @Override
    public double getPrice() {
        try { return Double.parseDouble(txtPrice.getText().trim()); }
        catch (Exception e) { return 0; }
    }

    @Override
    public int getQuantityML() {
        try { return Integer.parseInt(txtQuantityML.getText().trim()); }
        catch (Exception e) { return 0; }
    }

    @Override
    public String getImagePath() { return txtImagePath.getText().trim(); }

    @Override
    public int getStoreID() {
        try { return Integer.parseInt(txtStoreID.getText().trim()); }
        catch (Exception e) { return 0; }
    }

    @Override
    public int getStock() {
        try { return Integer.parseInt(txtStock.getText().trim()); }
        catch (Exception e) { return 0; }
    }

    @Override
    public boolean isAvailable() { return chkAvailable.isSelected(); }

    // Updated to show store info in the table
    @Override
    public void setPerfumeList(List<Perfume> perfumes) {
        tableModel.setRowCount(0);
        imageLabel.setIcon(null);
        imageLabel.setText("No Image");

        for (Perfume perfume : perfumes) {
            tableModel.addRow(new Object[]{
                    perfume.getPerfumeID(),
                    perfume.getPerfumeName(),
                    perfume.getProducerName(),
                    perfume.getPrice(),
                    perfume.getQuantityML(),
                    perfume.getImagePath(),

                    //  Display store info
                    perfume.getStoreName() != null ? perfume.getStoreName() : "—",
                    perfume.getStock(),
                    perfume.isAvailable() ? "Yes" : "No"
            });
        }
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}
