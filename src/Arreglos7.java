import javax.swing.JOptionPane;

public class Arreglos7 {
	
	
	int numeros []; 
	int cantidad; 
	
	
	public void iniciar() {
		
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos numeros va a registrar?")); 
		
		numeros = new int[cantidad]; 
		
		pedirNumeros(); 
		imprimirNumeros(); 
		System.out.println("-----------------");
		
		
	}
	
	public void pedirNumeros() {
		
		for (int i = 0; i < cantidad; i++) {
			
			numeros[i] = validarNumero("Numero " + (i+1) + ":"); 
		}
	}
	
	
	public void imprimirNumeros() {
		
		for(int i = 0; i < cantidad; i++) {
			
			System.out.println("Numero "+ (i+1) + ": " + numeros[i]);
		}
		
		
	}
	
	public int validarNumero(String mensaje) {
		int numero; 
		
		do {
			
			numero = Integer.parseInt(JOptionPane.showInputDialog(mensaje)); 
			
			if (numero % 2 == 0) {
				JOptionPane.showMessageDialog(null, "No se permiten numeros pares, vuelva a ingresar", "ERROR", JOptionPane.ERROR_MESSAGE);
			}
			
		}while(numero % 2 == 0); 
		
		return numero; 
	}

}
