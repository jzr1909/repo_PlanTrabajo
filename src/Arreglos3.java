import javax.swing.JOptionPane;

public class Arreglos3 {
	
	
	int numeros [] = new int [4]; 
	
	public void iniciar() {
		
		pedirNumeros(); 
		verificarNumeros(); 
		System.out.println("-----------------");
	}
	
	public void pedirNumeros(){
		
		for(int i = 0; i < 4; i++) {
			numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Numero " + (i+1) + ": ")); 
		}
	}
	
	
	public void verificarNumeros (){
		
		
		for (int i = 0; i < 4; i++) {
			
			if(numeros[i] == 10) {
				System.out.println("Numero igual a 10, en posicion: " + (i + 1));
			}
		}
		
	}

}
