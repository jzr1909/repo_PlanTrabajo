import javax.swing.JOptionPane;

public class Arreglos2 {
	
	
	
	int cantidad; 
	String nombres []; 


	public void iniciar() {
		
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos nombres va a registrar?")); 
		
		nombres = new String[cantidad]; 
		
		pedirNombres(); 
		imprimirNombres(); 
		System.out.println("-----------------");
		
		
	}
	
	public void pedirNombres() {
		for(int i = 0; i < cantidad; i++) {
			nombres[i] = JOptionPane.showInputDialog("Nombre "+ (i+1) + ":"); 
		}
	}
	
	
	public void imprimirNombres() {
		for(int i = 0; i < cantidad; i++) {
			
			System.out.println("Nombre "+ (i+1) + ":" + nombres[i]);
		}
	}
	
	

}
