package Bista;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import Modelo.Workout;
import Modelo.Works;
import Probak.CountDownTimer;
import Probak.View;

import java.awt.*;
import java.util.ArrayList;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class WorksPanel extends JPanel {

    private JTable table;
    private DefaultTableModel modelo;

    public WorksPanel(MainJFrame mainFrame, JPanel previousPanel, Workout work) {

        setLayout(new BorderLayout());

        // Panel principal con fondo degradado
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
        mainPanel.setLayout(new BorderLayout(10, 10)); // Espacios entre componentes
        add(mainPanel, BorderLayout.CENTER);

        // Panel superior con botones
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        topPanel.setOpaque(false);
        mainPanel.add(topPanel, BorderLayout.NORTH);

  

        // Tabla de ejercicios
        modelo = new DefaultTableModel(
                new Object[][]{},
                new String[]{"Izena", "Denbora", "Deskribapena", "Errepikapenak", "Serieak","Deskantzua"}) {
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };

        table = new JTable(modelo);
        table.setFont(new Font("Arial", Font.PLAIN, 12));
        table.setRowHeight(25);
        table.getTableHeader().setReorderingAllowed(false);

        JScrollPane scrollPane = new JScrollPane(table);
        mainPanel.add(scrollPane, BorderLayout.CENTER); // Se adapta automáticamente al tamaño

        // Agregar ejercicios a la tabla
        ArrayList<Works> ejercicios = work.getEjercicios();
        for (int i = 0; i < ejercicios.size(); i++) {
            Works e = ejercicios.get(i);
            modelo.addRow(new Object[]{
                    e.getIzena(),
                    e.getDembora(),
                    e.getDeskribapena(),
                    e.getErrepikapenak(),
                    e.getSeriea(),
                    e.getDeskantzua()
            });
        }
        JButton btnVolver = new JButton("← Volver");
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVolver.setBackground(new Color(0, 100, 0));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        btnVolver.addActionListener(e -> mainFrame.mostrarPanel(previousPanel));
        topPanel.add(btnVolver);
        JButton btnHasieratuEntrenamendua = new JButton("Hasieratu entrenamendua ->");
        btnHasieratuEntrenamendua.setForeground(Color.WHITE);
        btnHasieratuEntrenamendua.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnHasieratuEntrenamendua.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        btnHasieratuEntrenamendua.setBackground(new Color(0, 100, 0));
        topPanel.add(btnHasieratuEntrenamendua);
    }
}


