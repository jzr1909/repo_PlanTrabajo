import javax.swing.JOptionPane;

public class Arreglos9 {

	int matriz [][]; 
	int columnas, filas, numMayor; 
	int suma = 0;
	
	public void iniciar() {
		
		
		columnas = Integer.parseInt(JOptionPane.showInputDialog("Numero de columnas")); 
		filas = Integer.parseInt(JOptionPane.showInputDialog("Numero de filas")); 
		
		matriz = new int [filas][columnas];
		
		
		pedirNumeros(); 
		calcularSuma(); 
		numMayor(); 
		imprimir(); 
		System.out.println("-----------------");
		
		
	}
	
	
	public void pedirNumeros() {
		
		for(int i = 0; i < filas; i++) {
			
			for(int j = 0; j < columnas; j++) {
				
				matriz[i][j] = Integer.parseInt(JOptionPane.showInputDialog("Numero " + (j+1) + " en fila " + (i + 1)));
			}
		}
	}
	
	
	public void calcularSuma() {
		for (int i = 0; i < filas; i++) {
			
			for (int j = 0; j < columnas; j++) {
				
				suma = suma + matriz[i][j];
				
			}
		}
		
	}
	
	public void numMayor() {
	
		numMayor = 0; 
		for (int i = 0; i < filas; i++) {
			for (int j = 0; j < columnas; j++) {
				
				if(matriz[i][j] > numMayor) {
					numMayor = matriz[i][j]; 
				}
				
				
			}
		}
		
	}
	
	public void imprimir() {
		
		for(int i = 0; i < filas; i++) {
			for(int j = 0; j < columnas; j++) {
				
				System.out.print(matriz[i][j] + " ");
			}
			System.out.println();
		}
		
		
		System.out.println("Suma total: " + suma);
		System.out.println("Numero mayor: "+ numMayor);
	}
}


















