import javax.swing.JOptionPane;

public class Arreglos5 {

	
	
	int arreglo1 []= new int [5]; 
	int arreglo2 []= new int [5]; 
	int sumaArreglos [] = new int[5]; 
	
	
	public void iniciar () {
		
		pedirNumeros(); 
		sumarNumeros(); 
		imprimirNumeros(); 
		System.out.println("-----------------");
	}
	
	
	public void pedirNumeros(){
		
		
		for(int i = 0; i < 5; i++) {
			
			arreglo1[i] = Integer.parseInt(JOptionPane.showInputDialog("Arreglo 1\nNumero " + (i+1) + ":")); 
		}
		
		
		
        for(int i = 0; i < 5; i++) {
			
			arreglo2[i] = Integer.parseInt(JOptionPane.showInputDialog("Arreglo 2\nNumero " + (i+1) + ":")); 
		}
	}
	
	
	public void sumarNumeros() {
		
		for(int i = 0; i < 5; i++) {
			
			sumaArreglos[i] = arreglo1[i] + arreglo2[i]; 
		}
	}
	
	
	public void imprimirNumeros() {
		for (int i = 0; i < 5; i++) {
			System.out.println("Suma "+ (i+1) + ": " + sumaArreglos[i]);
		}
	}
}
