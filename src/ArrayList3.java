import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ArrayList3 {
	
	
	
	
	ArrayList<Integer> numeros = new ArrayList<>();
	
	public void iniciar() {
		
		 
		
		pedirNumeros();
		imprimirNum();
		System.out.println("-----------------");
	}
	
	public void pedirNumeros () {
		
		
		for(int i = 0; i < 4; i++) {
			
			numeros.add(Integer.parseInt(JOptionPane.showInputDialog("Numero " + (i+1) + ": "))) ; 
		}
		
	}
	
	public void imprimirNum() {
		
		System.out.println("Numero 1: " + numeros.get(0));
		System.out.println("Numero 4: " + numeros.get(3));
	}

}
