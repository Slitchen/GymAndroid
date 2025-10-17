package Bista;

import javax.swing.*;

public class MainJFrame extends JFrame {

    private JPanel panelActual;
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
        	
            new MainJFrame().setVisible(true);
            
        });
    }
     
    public MainJFrame() {
    	
    	LoginEtaErregistroa LEpanel = new LoginEtaErregistroa(this);
        setTitle("Toro Loco GYM");
        setSize(800, 600);        
        setLocationRelativeTo(null); 
        setResizable(true);          
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        mostrarPanel(LEpanel); 
    }

    public void mostrarPanel(JPanel nuevoPanel) {
    	
        if (panelActual != null) {
            remove(panelActual);
        }
        panelActual = nuevoPanel;
        add(panelActual);
        revalidate();
        repaint();
    }

    
}
