import javax.swing.JOptionPane;

public class PrimerMenu {
	
	SegundoMenu menu2 = new SegundoMenu(); 
	
		
		String menu = "PLAN DE TRABAJO\n" +
	            "1. Ejercicios de Arreglos\n" +
			    "2. Ejercicios de ArrayList\n" + 
	            "3. Ejercicios de HashMap\n" + 
			    "4. Salir\n" + 
	            "Selecione una por favor";
	           

	int opMenu; 

	public void menuVista() {
		
		do {
			
			
			opMenu = Integer.parseInt(JOptionPane.showInputDialog(menu)); 
			
			switch (opMenu) {
			
			case 1:
				menu2.menuArreglos(); 
				break;
				
	        case 2:
	    	    menu2.menuArrayList();
				break;
				
	        case 3:
	    	    menu2.menuHashMap();
	            break;
	          
	        case 4:

	            break;

			default:
				JOptionPane.showMessageDialog(null, "Opcion invalida", "ERROR", JOptionPane.ERROR_MESSAGE);
				break;
			}
		}while(opMenu != 4); 


	}

	

}
