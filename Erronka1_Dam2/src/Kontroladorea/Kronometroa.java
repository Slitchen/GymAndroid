package Kontroladorea;

import javax.swing.JOptionPane;

public class Kronometroa {
	
	public  void CuentaAtras ()throws InterruptedException {

        // Establece el tiempo inicial en segundos
        int segundos = 1;

        // Bucle para la cuenta atrás
        for (int i = segundos; i >= 0; i--) {
            JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
            // Espera un segundo
            Thread.sleep(1000);
        }

        System.out.println("¡Tiempo finalizado!");
    }
}
