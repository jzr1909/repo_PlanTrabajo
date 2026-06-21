import java.util.HashMap;

import javax.swing.JOptionPane;

public class HashMap2 {

	
	HashMap<String, Integer> productos = new HashMap<>(); 
	
	int continuar; 
	String buscarProducto; 
	
	public void iniciar() {
		
		pedirDatos(); 
		imprimirDato(); 
		System.out.println("-----------------");
	}
	
	
	public void pedirDatos() {
		
		String nombre; 
		int precio; 
		
		do {
			nombre = JOptionPane.showInputDialog("Nombre del producto: "); 
			precio = Integer.parseInt(JOptionPane.showInputDialog("Precio del producto")); 
			
			productos.put(nombre, precio); 
			
			
			
			continuar = Integer.parseInt(JOptionPane.showInputDialog("Ingrese 1 para salir, de lo contrario seguira registrando")); 
			
		}while(continuar != 1); 
	}
	
	
	public void imprimirDato() {
		 int registrar; 
		
		do {
		buscarProducto = JOptionPane.showInputDialog("Nombre del producto a buscar?"); 
		System.out.println("Precio: " + productos.get(buscarProducto));
		
		
		registrar = Integer.parseInt(JOptionPane.showInputDialog("1 para salir, de lo contrario seguira buscando")); 
		}while(registrar != 1); 
		
	}
}
