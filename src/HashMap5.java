import java.util.HashMap;

import javax.swing.JOptionPane;

public class HashMap5 {

	
	
	HashMap<String, String> ciudades = new HashMap<>(); 
	
	public void iniciar(){
		
		pedirDatos(); 
		buscarCiudad(); 
		System.out.println("-----------------");
	}
	
	public void pedirDatos() {
		int cantidad; 
		String ciudad, departamento; 
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantas ciudades va a registrar?")); 
		
		for(int i = 0; i < cantidad; i++) {
			
			ciudad = JOptionPane.showInputDialog("Nombre de la ciudad:"); 
			departamento = JOptionPane.showInputDialog("Departamento de la ciudad:"); 
			
			ciudades.put(ciudad, departamento); 
		}
	}
	
	public void buscarCiudad() {
		
		String buscar; 
		int continuar; 
		do {
			
			buscar = JOptionPane.showInputDialog("Ciudad a buscar"); 
			
			if(ciudades.containsKey(buscar)) {
				System.out.println("Departamento de " + buscar + ": " + ciudades.get(buscar));
			}else {
				System.out.println(" no existe " + buscar);
			}
			
			continuar = Integer.parseInt(JOptionPane.showInputDialog("1 para salir, de lo contrario seguira registrando")); 
		}while(continuar != 1); 
	}
}
