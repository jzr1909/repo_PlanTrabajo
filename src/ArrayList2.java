import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ArrayList2 {
	
	
	
	ArrayList<String> nombres = new ArrayList<>();
	
	int cantidad; 
	
	public void iniciar() {
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos nombres va registrar")); 
		
		
		pedirNombres(); 
		imprimirNombres();
		System.out.println("-----------------");
	}
	
	
	public void pedirNombres() {
		
		for(int i = 0; i < cantidad; i++) {
			
			nombres.add(JOptionPane.showInputDialog("Ingrese el nombre " + (1+i) + ": ")); 
			
		}
	}
	
	
	public void imprimirNombres() {
		
		for(int i = 0; i < cantidad; i++) {
			
			System.out.println("Nombre "  + (i+1) + ": "+ nombres.get(i));
		}
	}

}
