import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ArrayList1 {
	
	
	ArrayList<Integer> numeros = new ArrayList<>(); 
	int cantidad;
	int i = 0; 
	
	
	public void iniciar() {
		
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos numeros va a ingresar"));
		
	
		pedirNumeros();
		mostrarNumeros(); 
		System.out.println("-----------------");
		
	}
	
	
	public void pedirNumeros(){
		
		do {
			
			
			numeros.add(Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero " + (i+1) + ": ")));
			
			
			
			
			i++; 
		}while( i < cantidad); 
		
	}
	
	public void mostrarNumeros() {
		
		for (int i = 0; i < cantidad; i++) {
			System.out.println("Numero " + (i+1) + ": " + numeros.get(i));
		}
	}

}
