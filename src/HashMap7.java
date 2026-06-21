import java.util.HashMap;

import javax.swing.JOptionPane;

public class HashMap7 {

	
	
	HashMap <Integer, String> empleado = new HashMap<>(); 
	
	public void iniciar() {
		pedirDatos(); 
		buscarEmpleado(); 
		System.out.println("-----------------");
	}
	
	public void pedirDatos() {
		
		String nombre; 
		int id, cantidad; 
		
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos empleados va aregistrar?")); 
		for(int i = 0; i < cantidad; i++) {
			
			
			id = Integer.parseInt(JOptionPane.showInputDialog("Identificacion del empleado " + (i+1) + ":")); 
			nombre = JOptionPane.showInputDialog("Nombre del empleado " + (i+1) + ":"); 
			
			
			empleado.put(id, nombre); 
		}
	}
	
	public void buscarEmpleado() {
		
		int buscar, continuar; 
		
		do {
			 
			
			buscar = Integer.parseInt(JOptionPane.showInputDialog("Identificacion del empleado a buscar:")); 
			
			if(empleado.containsKey(buscar)) {
				System.out.println("Empleado encontrado || " + "ID: " + buscar + " Nombre: " + empleado.get(buscar));
				
			}else {
				System.out.println("Empleado no encontrado");
			}
			
			
			
			continuar = Integer.parseInt(JOptionPane.showInputDialog("1 para salir, de lo contrario seguira registrando"));
		}while(continuar != 1); 
	}
}
