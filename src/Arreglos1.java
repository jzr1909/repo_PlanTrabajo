import javax.swing.JOptionPane;

public class Arreglos1 {
	
	int cantidad; 
	int arreglo []; 
	
	public void iniciar() {
		
		
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos numeros va a guardar?")); 
		
		arreglo = new int[cantidad]; 
		
		ingresarNumeros(); 
		mostrarNumeros(); 
		System.out.println("-----------------");
		
	}
	
	
	public void ingresarNumeros() {
		for(int i = 0; i < cantidad; i++) {
			arreglo[i] = Integer.parseInt(JOptionPane.showInputDialog("Numero "+ (i+1) + ":")); 
		}
	}
	
	public void mostrarNumeros() {
		for(int i = 0; i < cantidad; i++) {
			System.out.println("Numero " + (i+1) + ": " + arreglo[i]);
		}
	}

}
