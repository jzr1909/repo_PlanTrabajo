import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ArrayList7 {
	
	ArrayList<Integer> numeros = new ArrayList<>(); 
	int suma = 0; 
	
	public void iniciar() {
		
		pedirDatos(); 
		calcularSuma(); 
		imprimirSuma(); 
		System.out.println("-----------------");
	}
	
	
	public void pedirDatos() {
		
		for(int i = 0; i < 10; i++) {
			
			numeros.add(validarNumeros("Ingrese el numero "+ (i+1) + ":")); 
			System.out.println("Numero " + (i+1) + ": " + numeros.get(i));
		}
	}
	
	public void calcularSuma() {
		
		for (int i = 0; i < 10; i++) {
			
			suma = suma + numeros.get(i); 
			
		}
	}
	
	public void imprimirSuma() {
		
		System.out.println("Suma: " + suma);
	}
	
	
	public int validarNumeros(String mensaje) {
		int numero; 
		
		do {
			numero = Integer.parseInt(JOptionPane.showInputDialog(mensaje)); 
			
			if (numero % 2 != 0) {
				
				JOptionPane.showMessageDialog(null, "No se permiten numeros impares","ERROR", JOptionPane.ERROR_MESSAGE);
				
			}
			
		}while(numero % 2 != 0); 
		return numero; 
	}

}
