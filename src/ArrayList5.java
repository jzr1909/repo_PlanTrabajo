import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ArrayList5 {
	
	
	ArrayList<Integer> numeros = new ArrayList<>(); 
	
	
	public void iniciar() {
		
		
		pedirNumeros();
		verificarNumeros(); 
		System.out.println("-----------------");
		
	}
	
	
	public void pedirNumeros() {
		
		for (int i = 0; i < 4; i++) {
			numeros.add(Integer.parseInt(JOptionPane.showInputDialog("Numero " + (i+1) + ": ")));
			
		}
	}
	
	public void verificarNumeros() {
		
		for (int i = 0; i < 4; i++) {
			
			if (numeros.get(i) == 10) {
				
				System.out.println("Se encontro el numero 10 en la posicion: " + (i+1));
			}else {
				System.out.println("No se encontro");
			}
		}
	}

}
