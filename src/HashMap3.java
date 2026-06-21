import java.util.HashMap;

import javax.swing.JOptionPane;

public class HashMap3 {
	
	HashMap<String, String> persona = new HashMap<>(); 
	
	public void iniciar() {
		
		pedirDatos(); 
		buscarPersona(); 
		System.out.println("-----------------");
	}
	
	public void pedirDatos() {
		
		String nombre, numero; 
		
		int continuar; 
		
		do {
			
			nombre = JOptionPane.showInputDialog("Nombre de la persona: "); 
			numero = JOptionPane.showInputDialog("Numero de la persona: "); 
			
			
			persona.put(nombre, numero); 
			
			
			continuar = Integer.parseInt(JOptionPane.showInputDialog("1 para salir, de lo contrario seguira registrando")); 
		}while(continuar != 1); 
		
	}
	
	public void buscarPersona() {
		
		String buscar; 
		
		buscar = JOptionPane.showInputDialog("Que persona va a buscar?");
		
		if(persona.containsKey(buscar)) {
			
			System.out.println("Numero: " + persona.get(buscar));
		}else {
			
			System.out.print(" no existe " + buscar);
			
		}
		
		 
	}

}
