import javax.swing.JOptionPane;

public class Arreglos4 {
	
	

	int numeros [] = new int [8];
	int contPares = 0; 
	int contImpar = 0; 
	
	public void iniciar() {
		
		pedirNumeros(); 
		verificarPares(); 
		imprimirResultado(); 
		System.out.println("-----------------");
	}
	
	public void pedirNumeros(){
		
		for(int i = 0; i < 8; i++) {
			numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Numero " + (i+1) + ": ")); 
		}
	}
	
	
	public void verificarPares (){
		
		
		for (int i = 0; i < 8; i++) {
			
			if(numeros[i] % 2 == 0) {
				System.out.println("Numero par:  " + numeros[i]);
				contPares++; 
			}
			else {
				contImpar++;
			}
		}
	}
	
	public void imprimirResultado() {
		System.out.println("Cantidad pares: " + contPares);
		System.out.println("Cantidad impares: " + contImpar);
	}

}
	
