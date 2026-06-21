import javax.swing.JOptionPane;

public class SegundoMenu {
	
	

	public void menuArreglos() {
		
		String menu = "ARREGLOS\n" + 
		              "1. Ejercicio 1\n" +
		              "2. Ejercicio 2\n" +
		              "3. Ejercicio 3\n" +
		              "4. Ejercicio 4\n" +
		              "5. Ejercicio 5\n" +
		              "6. Ejercicio 6\n" +
		              "7. Ejercicio 7\n" +
		              "8. Ejercicio 8\n" +
		              "9. Ejercicio 9\n " +
		              "10. Salir "; 
			
		int opMenu; 
		
		do {
			opMenu = Integer.parseInt(JOptionPane.showInputDialog(menu)); 
			
			switch (opMenu) {
			case 1:
				Arreglos1 p1 = new Arreglos1(); 
				p1.iniciar();
				break;
				
			case 2: 
				Arreglos2 p2 = new Arreglos2(); 
				p2.iniciar(); 
				break; 
				
			case 3: 
				Arreglos3 p3 = new Arreglos3(); 
				p3.iniciar();
				break;
				
			case 4: 
				Arreglos4 p4 = new Arreglos4(); 
				p4.iniciar();
				break;
				
			case 5: 
				Arreglos5 p5 = new Arreglos5(); 
				p5.iniciar();
				break;
				
			case 6: 
				Arreglos6 p6 = new Arreglos6(); 
				p6.iniciar();
				break;
				
			case 7: 
				Arreglos7 p7 = new Arreglos7(); 
				p7.iniciar();
				break;
				
			case 8: 
				Arreglos8 p8 = new Arreglos8(); 
				p8.iniciar();
				break;
				
			case 9: 
				Arreglos9 p9 = new Arreglos9(); 
				p9.iniciar();
				break;
				
			case 10: 
				
				break;

			default:
				JOptionPane.showMessageDialog(null, "Opcion invalida","ERROR", JOptionPane.ERROR_MESSAGE);
				break;
			}
		}while(opMenu != 10); 
	}
	
	public void menuArrayList() {
		
		String menu = "ARRAYLIST\n" + 
	              "1. Ejercicio 1\n" +
	              "2. Ejercicio 2\n" +
	              "3. Ejercicio 3\n" +
	              "4. Ejercicio 4\n" +
	              "5. Ejercicio 5\n" +
	              "6. Ejercicio 6\n" +
	              "7. Ejercicio 7\n" +
	              "8. Salir "; 
	
	
	int opMenu; 
	
	  do {
		opMenu = Integer.parseInt(JOptionPane.showInputDialog(menu)); 
		
		switch (opMenu) {
		case 1:
			ArrayList1  p10 = new ArrayList1(); 
			p10.iniciar();
			break;
			
		case 2: 
			ArrayList2 p11 = new ArrayList2(); 
			p11.iniciar(); 
			break;
			
		case 3:
			ArrayList3 p12 = new ArrayList3(); 
			p12.iniciar();
			break;
			
		case 4: 
			ArrayList4 p13 = new ArrayList4(); 
			p13.iniciar();
			break;
			
		case 5: 
			ArrayList5 p14 = new ArrayList5();
			p14.iniciar(); 
			break;
			
		case 6: 
			ArrayList6 p15 = new ArrayList6(); 
			p15.iniciar();
			break;
			
		case 7: 
			ArrayList7 p16 = new ArrayList7(); 
			p16.iniciar();
			break;
			
		case 8: 
			break;
		
			

		default:
			JOptionPane.showMessageDialog(null, "Opcion invalida","ERROR", JOptionPane.ERROR_MESSAGE);
			break;
		}
	  }while(opMenu != 8);
	  
	  
	  
	}
	public void menuHashMap() {
		
		 
		String menu = "HASHMAP\n" + 
	              "1. Ejercicio 1\n" +
	              "2. Ejercicio 2\n" +
	              "3. Ejercicio 3\n" +
	              "4. Ejercicio 4\n" +
	              "5. Ejercicio 5\n" +
	              "6. Ejercicio 6\n" +
	              "7. Ejercicio 7\n" +
	              "8. Ejercicio 8\n" +
	              "9. Salir "; 
	
	
	int opMenu; 
	
	  do {
		opMenu = Integer.parseInt(JOptionPane.showInputDialog(menu)); 
		
		switch (opMenu) {
		case 1:
			HashMap1 p17 = new HashMap1(); 
			p17.iniciar();
			break;
			
		case 2: 
			HashMap2 p18 = new HashMap2(); 
			p18.iniciar();
			break; 
		case 3:
			HashMap3 p19 = new HashMap3(); 
			p19.iniciar();
			break;
		case 4: 
			HashMap4 p20 = new HashMap4(); 
			p20.iniciar();
			break;
		case 5: 
			HashMap5 p21 = new HashMap5(); 
			p21.iniciar();
			break;
		case 6: 
			HashMap6 p22 = new HashMap6(); 
			p22.iniciar();
			break;
		case 7: 
			HashMap7 p23 = new HashMap7(); 
			p23.iniciar();
			break;
		case 8: 
			HashMap8 p24 = new HashMap8(); 
			p24.iniciar();
			break;
		case 9: 
			break;
		
			

		default:
			JOptionPane.showMessageDialog(null, "Opcion invalida","ERROR", JOptionPane.ERROR_MESSAGE);
			break;
		}
	  }while(opMenu != 9);
		
	}

}
