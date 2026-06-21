import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class HashMap1 {
	
	
	
	HashMap <Integer, String> estudiantes = new HashMap<>(); 
	
	
	public void iniciar() {
		
		pedirDatos(); 
		imprimirDatos(); 
		System.out.println("-----------------");
	}
	
	public void pedirDatos() {
		
		int codigo; 
		String nombre; 
		
		for(int i = 0; i < 5; i++ ) {
			codigo = Integer.parseInt(JOptionPane.showInputDialog("Cual es el codigo del estudiante?")); 
			nombre = JOptionPane.showInputDialog("Cual es el nombre del estudiante"); 
			
			estudiantes.put(codigo, nombre); 
		}
		
	}
	
	public void imprimirDatos() {
		
		for(Map.Entry<Integer, String> entry : estudiantes.entrySet()) {
			
			System.out.println("Codigo: " + entry.getKey() + " Nombre: " + entry.getValue());
		}
	}

}
