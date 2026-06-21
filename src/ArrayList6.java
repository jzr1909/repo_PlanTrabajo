import java.util.ArrayList;

import javax.swing.JOptionPane;

public class ArrayList6 {

	
	
	ArrayList<Integer> numeros = new ArrayList<>(); 
	
	int contPares, contImpares; 
	
	public void iniciar() {
		
		pedirDatos();
		validarPares(); 
		imprimirCantidad(); 
		System.out.println("-----------------");
	}
	
	public void pedirDatos() {
		
		for(int i = 0; i < 8; i++) {
			
			numeros.add(Integer.parseInt(JOptionPane.showInputDialog("Numero " + (i+1) + ": " ))); 
			
			
		}
	}
	public void validarPares() {
		
		for(int i = 0; i < 8; i++) {
			
			if (numeros.get(i) % 2 == 0) {
				
				System.out.println( numeros.get(i) + " : numero par");
				contPares++; 
			}else {
				System.out.println(  numeros.get(i)+ " : numero impar");
				contImpares++; 
			}
		}
	}
	
	public void imprimirCantidad() {
		System.out.println("Numeros pares: " + contPares);
		System.out.println("Numeros impares: " + contImpares);
	}
}
