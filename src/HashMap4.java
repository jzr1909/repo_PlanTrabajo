import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class HashMap4 {
	
	
	HashMap<String, Double> estudiantes = new HashMap<>(); 
	
	
	public void iniciar() {
		
		pedirDatos();
		mostrarEstudiantes(); 
		System.out.println("-----------------");
	}
	
	
	public void pedirDatos() {
		
		String nombre; 
		double nota; 
		int continuar; 
		
		do {
			
			nombre = JOptionPane.showInputDialog("Nombre del estudiante:"); 
			nota = Double.parseDouble(JOptionPane.showInputDialog("Nota del estudiante:")); 
			
			estudiantes.put(nombre, nota); 
			
			
			
			continuar = Integer.parseInt(JOptionPane.showInputDialog("1. para salir, de lo contrario seguira registrando")); 
		}while(continuar != 1); 
	}
	
	public void mostrarEstudiantes() {
		
		for(Map.Entry<String, Double> entry : estudiantes.entrySet()){
			if(entry.getValue() > 3.5) {
				
				System.out.println(entry.getKey() + " | " + entry.getValue());
			}
		}
		
		
	}

}
