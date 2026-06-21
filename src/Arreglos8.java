import javax.swing.JOptionPane;

public class Arreglos8 {
	
	
	int numeros [][] = new int [3][3]; 
	
	public void iniciar() {
		
		pedirNumeros(); 
		imprimirMatriz(); 
		System.out.println("-----------------");
		
	}
	
	public void pedirNumeros() {
		
		for (int i = 0; i < 3; i++) {
			
			for(int j = 0; j < 3; j++) {
				
				numeros[i][j] = Integer.parseInt(JOptionPane.showInputDialog("Numero " + (1+j) + ":")); 
			}
			
		}
	}
	
	
	public void imprimirMatriz() {
		
		for (int i = 0; i < 3; i++) {
			
			for(int j = 0; j < 3; j++) {
				
				System.out.print(numeros[i][j] + " ");
				
				
			}
			System.out.println();
		}
	}
	
	

}
