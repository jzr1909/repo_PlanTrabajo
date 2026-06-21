import javax.swing.JOptionPane;
import java.util.ArrayList; 

public class ArrayList4 {
	
	
	ArrayList<Double> numeros = new ArrayList<>(); 
	int cantidad; 
	double suma = 0; 
	
	public void iniciar () {
		
		cantidad = Integer.parseInt(JOptionPane.showInputDialog("Cuantos numeros va a ingresar?")); 
		
		
		pedirNumeros(); 
		sumarNumeros(); 
		imprimir(); 
		System.out.println("-----------------");

		
		
	}
	
	
	public void pedirNumeros(){
		
		for(int i = 0; i < cantidad; i++) {
			numeros.add(Double.parseDouble(JOptionPane.showInputDialog("Numero " + (i+1) + ": "))); 
			System.out.println("Numero " + (i+1) + ": " + numeros.get(i));
		}
		
	}
	
	public void sumarNumeros() {
		
		for(int i = 0; i < cantidad; i++) {
			
			suma = suma + numeros.get(i); 
			
		}
	}
	
	public void imprimir() {
		
		System.out.println("Suma: " + suma);
	}
}
