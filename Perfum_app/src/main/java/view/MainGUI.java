package view;

import javax.swing.*;
import java.awt.*;

public class MainGUI extends JFrame {

    private JButton btnPerfumes;
    private JButton btnStores;
    private JButton btnSearch;

    public MainGUI() {
        setTitle("Perfume App");
        setSize(400, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initComponents();
        initLayout();
        initActions();

        setVisible(true);
    }

    private void initComponents() {
        btnPerfumes = new JButton("Manage Perfumes");
        btnStores = new JButton("Manage Stores");
        btnSearch = new JButton("Search / Filter");
    }

    private void initLayout() {
        JPanel panel = new JPanel(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));

        panel.add(btnPerfumes);
        panel.add(btnStores);
        panel.add(btnSearch);

        add(panel);
    }

    private void initActions() {
        btnPerfumes.addActionListener(e -> new PerfumeGUI());
        btnStores.addActionListener(e -> new StoreGUI());
        btnSearch.addActionListener(e -> new SearchGUI());
    }
}