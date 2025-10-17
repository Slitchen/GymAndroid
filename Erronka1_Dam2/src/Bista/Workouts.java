package Bista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import Kontroladorea.WorkoutDBGet;
import Kontroladorea.WorkoutsFunction;
import Modelo.Workout;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.ArrayList;

public class Workouts extends JPanel {

    private static final long serialVersionUID = 1L;
    private JTable table;
    private DefaultTableModel modelo;

    public Workouts(MainJFrame mainFrame, LoginPanel Lpanel) {

        WorkoutsFunction WrkFunction = new WorkoutsFunction();
        WorkoutDBGet wrkbdg = new WorkoutDBGet();
        ArrayList<Workout> list = wrkbdg.obtenerDatosSimulados();

        setLayout(new BorderLayout());

        // Fondo degradado
        JPanel mainPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int w = getWidth();
                int h = getHeight();
                GradientPaint gp = new GradientPaint(0, 0, new Color(0, 200, 0), w, h, new Color(255, 120, 0));
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        // Botón Volver
        JButton btnVolver = new JButton("← Volver");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVolver.setBackground(new Color(0, 100, 0));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFocusPainted(false);
        btnVolver.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        btnVolver.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnVolver.addActionListener((ActionEvent e) -> mainFrame.mostrarPanel(Lpanel));

        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);
        topPanel.add(btnVolver);
        mainPanel.add(topPanel, BorderLayout.NORTH);

        // Tabla de workouts
        modelo = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Izena Workout", "Maila", "Dembora Totala", "Debora Aurreikusita", "Data", "% Ariketak Eginda"}) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(modelo);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(20);
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setResizingAllowed(false);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        // Llenar tabla
        WrkFunction.agregarFila(wrkbdg, modelo);

        // Evento de selección
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(event -> {
            if (!event.getValueIsAdjusting()) {
                int fila = table.getSelectedRow();
                if (fila >= 0) {
                    Workout w = list.get(fila);
                    WorksPanel wp = new WorksPanel(mainFrame, this, w);
                    mainFrame.mostrarPanel(wp);
                }
            }
        });
    }
}


