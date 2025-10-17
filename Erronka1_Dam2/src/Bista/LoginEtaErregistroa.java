package Bista;

import javax.swing.*;
import java.awt.*;

public class LoginEtaErregistroa extends JPanel {

    public LoginEtaErregistroa(MainJFrame mainFrame) {

        setLayout(new BorderLayout()); 

        JPanel mainPanel = new JPanel() {
        	
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(0, 255, 0);
                Color color2 = new Color(255, 80, 0);
                GradientPaint gp = new GradientPaint(0, 0, color1, w, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        JLabel titulo = new JLabel("Toro Loco GYM", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(Color.BLACK);
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(titulo, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(50, 100, 50, 100));

        JButton loginButton = new JButton("Saioa hasi");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        loginButton.setBackground(Color.DARK_GRAY);
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        loginButton.addActionListener(e -> {
            LoginPanel Lpanel = new LoginPanel(mainFrame, this);
            mainFrame.mostrarPanel(Lpanel);
        });

        JButton registroButton = new JButton("Erregistratu");
        registroButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        registroButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        registroButton.setBackground(Color.DARK_GRAY);
        registroButton.setForeground(Color.WHITE);
        registroButton.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        registroButton.addActionListener(e -> {
            ErregistroPanel Epanel = new ErregistroPanel(mainFrame, this);
            mainFrame.mostrarPanel(Epanel);
        });

        centerPanel.add(loginButton);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 20))); // espacio entre botones
        centerPanel.add(registroButton);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel("© 2025 ToroLoco GYM. Todos los derechos reservados.", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        footer.setForeground(Color.BLACK);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(footer, BorderLayout.SOUTH);
    }
}
