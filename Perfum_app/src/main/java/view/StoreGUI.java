package view;

import model.PerfumeStore;
import presenter.IStoreGUI;
import presenter.StorePresenter;
import model.repository.StoreRepository;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class StoreGUI extends JFrame implements IStoreGUI {

    private StorePresenter presenter;

    private JTextField txtStoreID;
    private JTextField txtStoreName;
    private JTextField txtCity;
    private JTextField txtAddress;
    private JTextField txtPhone;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnLoadAll;

    private JTable storeTable;
    private DefaultTableModel tableModel;

    public StoreGUI() {
        presenter = new StorePresenter(this, new StoreRepository());
        setTitle("Store Management");
        setSize(850, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        initLayout();
        initActions();

        //presenter.loadStores();

        setVisible(true);
    }

    private void initComponents() {
        txtStoreID = new JTextField(10);
        txtStoreName = new JTextField(15);
        txtCity = new JTextField(15);
        txtAddress = new JTextField(20);
        txtPhone = new JTextField(15);

        btnAdd = new JButton("Add");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnLoadAll = new JButton("Load All");

        tableModel = new DefaultTableModel();
        tableModel.setColumnIdentifiers(new Object[]{
                "ID", "Store Name", "City", "Address", "Phone"
        });

        storeTable = new JTable(tableModel);
        storeTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
    }

    private void initLayout() {
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 5, 5));
        inputPanel.add(new JLabel("Store ID:"));
        inputPanel.add(txtStoreID);
        inputPanel.add(new JLabel("Store Name:"));
        inputPanel.add(txtStoreName);
        inputPanel.add(new JLabel("City:"));
        inputPanel.add(txtCity);
        inputPanel.add(new JLabel("Address:"));
        inputPanel.add(txtAddress);
        inputPanel.add(new JLabel("Phone:"));
        inputPanel.add(txtPhone);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnLoadAll);

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(inputPanel, BorderLayout.CENTER);
        leftPanel.add(buttonPanel, BorderLayout.SOUTH);

        JScrollPane scrollPane = new JScrollPane(storeTable);

        setLayout(new BorderLayout(10, 10));
        add(leftPanel, BorderLayout.WEST);
        add(scrollPane, BorderLayout.CENTER);
    }

    private void initActions() {
        btnAdd.addActionListener(e -> presenter.addStore());
        btnUpdate.addActionListener(e -> presenter.updateStore());
        btnDelete.addActionListener(e -> presenter.deleteStore());
        btnLoadAll.addActionListener(e -> presenter.loadStores());

        storeTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && storeTable.getSelectedRow() != -1) {
                int row = storeTable.getSelectedRow();

                txtStoreID.setText(tableModel.getValueAt(row, 0).toString());
                txtStoreName.setText(tableModel.getValueAt(row, 1).toString());
                txtCity.setText(tableModel.getValueAt(row, 2).toString());
                txtAddress.setText(tableModel.getValueAt(row, 3).toString());
                txtPhone.setText(tableModel.getValueAt(row, 4).toString());
            }
        });
    }

    @Override
    public int getStoreID() {
        String text = txtStoreID.getText().trim();
        if (text.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(text);
    }

    @Override
    public String getStoreName() {
        return txtStoreName.getText().trim();
    }

    @Override
    public String getCity() {
        return txtCity.getText().trim();
    }

    @Override
    public String getAddress() {
        return txtAddress.getText().trim();
    }

    @Override
    public String getPhone() {
        return txtPhone.getText().trim();
    }

    @Override
    public void setStoreList(List<PerfumeStore> stores) {
        tableModel.setRowCount(0);

        for (PerfumeStore store : stores) {
            tableModel.addRow(new Object[]{
                    store.getStoreID(),
                    store.getStoreName(),
                    store.getCity(),
                    store.getAddress(),
                    store.getPhone()
            });
        }
    }

    @Override
    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }
}