package Kontroladorea;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;
import Modelo.Workout;
import Modelo.Works;

public class WorkoutsFunction {

	 public void agregarFila(WorkoutDBGet wrkbdg, DefaultTableModel modelo) {

	        ArrayList<Workout> list = wrkbdg.obtenerDatosSimulados();
	        
	        for (int i = 0; i < list.size(); i++) {
	            Workout w = list.get(i); 

	            Object[] fila = new Object[] {
	                w.getIzena(),          
	                w.getMaila(),
	                w.getDenbora_tot(),     
	                w.getTiempo_pre(),       
	                w.getData(),
	                w.getEjercicio_comple()  
	            };
	            modelo.addRow(fila); 
	        }
	    }
}
