package Bista;

import javax.swing.*;

import Kontroladorea.LoginFunction;

import java.awt.*;
import java.util.Arrays;
import java.util.prefs.Preferences;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class LoginPanel extends JPanel {
    private JTextField UsersTextField;
    private JPasswordField txtPassword;

    public LoginPanel(MainJFrame mainFrame, LoginEtaErregistroa LEpanel) {
    	
        setLayout(new BorderLayout());

        JPanel mainPanel = new JPanel() {
     
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                int w = getWidth();
                int h = getHeight();
                Color color1 = new Color(0, 200, 0); 
                Color color2 = new Color(255, 120, 0); 
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, h, color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, w, h);
            }
        };
        mainPanel.setLayout(new BorderLayout());
        add(mainPanel, BorderLayout.CENTER);

        JLabel titulo = new JLabel("Saioa Hasi", SwingConstants.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        mainPanel.add(titulo, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel();
        centerPanel.setOpaque(false);
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 100, 20, 100));

        JLabel lblUsuario = new JLabel("Erabiltzailea:");
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblUsuario.setForeground(Color.WHITE);
        lblUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);

        UsersTextField = new JTextField(15);
        UsersTextField.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        UsersTextField.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel lblPassword = new JLabel("Pasahitza:");
        lblPassword.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblPassword.setForeground(Color.WHITE);
        lblPassword.setAlignmentX(Component.CENTER_ALIGNMENT);

        txtPassword = new JPasswordField();
        txtPassword.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        txtPassword.setAlignmentX(Component.CENTER_ALIGNMENT);

        JCheckBox checkboxUserG = new JCheckBox("Erabiltzilea Gogoratu");
        checkboxUserG.setOpaque(false);
        checkboxUserG.setForeground(Color.WHITE);
        checkboxUserG.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton btnLogin = new JButton("- - >");
        btnLogin.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnLogin.setMaximumSize(new Dimension(80, 30));
       
        centerPanel.add(lblUsuario);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        centerPanel.add(UsersTextField);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(lblPassword);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 5)));
        centerPanel.add(txtPassword);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        centerPanel.add(checkboxUserG);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        centerPanel.add(btnLogin);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        JLabel footer = new JLabel("© 2025 Toro Loco GYM", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footer.setForeground(Color.WHITE);
        footer.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        mainPanel.add(footer, BorderLayout.SOUTH);

        // Botón volver en esquina superior izquierda
        JButton btnVolver = new JButton("← Vueltatu");
        btnVolver.addActionListener(new ActionListener() {
        	public void actionPerformed(ActionEvent e) {
        		mainFrame.mostrarPanel(LEpanel);
        	}
        });
        btnVolver.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnVolver.setBackground(new Color(0, 100, 0));
        btnVolver.setForeground(Color.WHITE);
        btnVolver.setFocusPainted(false);
        btnVolver.setBorder(BorderFactory.createLineBorder(Color.WHITE, 2));
        btnVolver.setCursor(new Cursor(Cursor.HAND_CURSOR));
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        topPanel.setOpaque(false);
        topPanel.add(btnVolver);
        mainPanel.add(topPanel, BorderLayout.NORTH);
      
        Preferences prefs = Preferences.userRoot().node("Erronka1_Dam2");
        UsersTextField.setText(prefs.get("usuario", ""));
        txtPassword.setText(prefs.get("password", ""));
        checkboxUserG.setSelected(!UsersTextField.getText().isEmpty());

        btnLogin.addActionListener(e -> {
        	LoginFunction loginBtn = new LoginFunction();
        	loginBtn.loginBtn(UsersTextField, txtPassword, checkboxUserG, prefs, mainFrame, this);
        });
    }
}


