import java.util.HashMap;
import java.util.Map;

import javax.swing.JOptionPane;

public class HashMap6 {
	
	
	HashMap <String, Integer> productos = new HashMap<>(); 
	
	public void iniciar() {
		pedirDatos(); 
		imprimirDatos(); 
		System.out.println("-----------------");
	}
	
	
	public void pedirDatos() {
		
		String nombre; 
		int precio, cantidad; 
		
		
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos productos va a registrar")); 
		
		for (int i = 0; i < cantidad; i++) {
			
			nombre = JOptionPane.showInputDialog("Nombre del producto " + (i+1) + ": "); 
			precio = Integer.parseInt(JOptionPane.showInputDialog("Precio del prodcuto " + (i+1) +": ")); 
			
			
			productos.put(nombre, precio); 
		}
		
		
	}
	
	public void imprimirDatos() {
		
		for(Map.Entry<String, Integer> entry : productos.entrySet()) {
			
			System.out.println("Producto: " +  entry.getKey() + " --- Precio: " + entry.getValue());
		}
	}

}
