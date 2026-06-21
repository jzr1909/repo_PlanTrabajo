import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class HashMap8 {
	
	HashMap<String, Double> estudiantes = new HashMap<>(); 

	String materia; 
	double nota, promedio; 
	double suma = 0;
	int cantidad; 
	
	
	public void iniciar() {
		
		pedirDatos(); 
		calcularPromedio(); 
		imprimirPromedio(); 
		System.out.println("-----------------");
	}
	
	public void pedirDatos() {
		
		 cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos estudiantes va a registrar: ")); 
		
		for(int i = 0; i < cantidad; i++) {
			
			materia = JOptionPane.showInputDialog("Nombre de la materia:"); 
			nota = Double.parseDouble(JOptionPane.showInputDialog("Nota de " + materia + ": ")); 
			
			estudiantes.put(materia, nota); 
		}
	}
	
	public void calcularPromedio() {
		
		for(Map.Entry<String, Double> entry : estudiantes.entrySet()) {
			
			suma += entry.getValue(); 
			
			
		}
		
		promedio = suma / cantidad; 
	}
	
	public void imprimirPromedio() {
		
		System.out.println("Suma total: " + suma);
		System.out.println("Promedio de las notas: " + promedio );
	}
}
