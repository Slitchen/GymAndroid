package Kontroladorea;

import java.awt.event.ActionListener;
import java.util.Arrays;
import java.util.prefs.Preferences;

import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import Bista.LoginPanel;
import Bista.MainJFrame;
import Bista.Workouts;

public class LoginFunction {

	public void loginBtn(JTextField UsersTextField ,JPasswordField txtPassword , JCheckBox checkboxUserG , Preferences prefs , MainJFrame mainFrame ,LoginPanel loginpanel) {
	 String erabiltzailea = UsersTextField.getText();
     char[] passwordChars = txtPassword.getPassword();
     char[] Pass = {'1','2','3'};

     if(Arrays.equals(passwordChars, Pass) && "ToroAdmin".equals(erabiltzailea)) {
         JOptionPane.showMessageDialog(null, "Saioa Hasi Duzu");
         if(checkboxUserG.isSelected()) {
             prefs.put("usuario", UsersTextField.getText());
             prefs.put("password", new String(txtPassword.getPassword()));
         } else {
             prefs.remove("usuario");
             prefs.remove("password");
         }
         Workouts wrk = new Workouts(mainFrame,loginpanel);
         mainFrame.mostrarPanel(wrk);
     } else {
         JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
     }
	}


	
}
