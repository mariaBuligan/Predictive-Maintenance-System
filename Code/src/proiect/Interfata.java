package proiect;
import java.io.File; 
import java.io.FileNotFoundException;  
import java.util.Scanner;
import java.util.ArrayList;

public class Interfata {
	
    public static Model creare_model(String file_name, Aparat a){
    	Model model_nou = null;
        ArrayList<Double> nr = new ArrayList<>();
        try {
            File myObj = new File(file_name);
            Scanner myReader = new Scanner(myObj);
            
            String data = myReader.nextLine();
            String tip = myReader.nextLine();
            String model = myReader.nextLine();
            
            while (myReader.hasNextDouble()) {
              
              Double n = myReader.nextDouble();
              nr.add(n);
            }
            myReader.close();
            
             model_nou = new Model(TipModel.valueOf(model),data,TipDate.valueOf(tip),a,nr);
            
          } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
          }
        
        return model_nou;
    }
    

    public static Persoana find_proprietar(String telefon, ArrayList<Persoana> pers) {
    		
    	for(Persoana item:pers) {
    		if(item.getTel().equals(telefon)) {
    			return item;
    		}
    	}
    	return null;
    }
	
	public static void main(String[] args) {
		ArrayList<Persoana> pers = new ArrayList<Persoana>();
		int count_file = 1;
		System.out.println("Current working directory: " + System.getProperty("user.dir"));
		
		Scanner scanner = new Scanner(System.in);
		System.out.println("p = inregistrare Persoana");
		System.out.println("a = adaugare Aparat");
		System.out.println("i = afisare Informatii si alerte");
		
		System.out.println("Enter p/a/i (Press 0 for exit):");
		  
		 char l = scanner.next().charAt(0);
		 scanner.nextLine();
		  
		 
		  while(l != '0') {
			  if(l == 'p') {
				  System.out.println("Introduceti datelei noii Persoane\n");
				  
				  System.out.println("Introduceti numele:");String nume = scanner.nextLine();
				  System.out.println("Introduceti nr de telefon:");String telefon = scanner.nextLine();
				  
				  Persoana p = new Persoana(nume,telefon);
				  pers.add(p);
				  
				  
			}else if(l == 'a') {
				  System.out.println("Introduceti datelei aparatului:");
				  
				  System.out.println("Introduceti anul de fabricatie");int an = scanner.nextInt();
				  scanner.nextLine();
				  System.out.println("Introduceti tipul(Tractor/Macara/Stivuitor/Buldozer/Betoniera):");String tip = scanner.nextLine();
				  System.out.println("Introduceti telefonul d-voastra:");String telefon = scanner.nextLine();
				  
				 Persoana p = find_proprietar(telefon,pers);
				 
				 Aparat a = new Aparat(an, TipAparat.valueOf(tip), p);
				 p.addAparat(a);
				 
				 String fisier = "aparat"+count_file;
				 
				 count_file++;
				 if(count_file == 9 ) count_file  = 1;
				 
				 creare_model(fisier,a);
				 
				
			}else if(l == 'i'){
				 
				 System.out.println("Introduceti telefonul d-voastra"); String telefon = scanner.nextLine();
				 
				 Persoana p = find_proprietar(telefon,pers);
				 
				 System.out.println("Aparatele dumneavoastra:");
				 ArrayList <Aparat> aparate = p.getAparate();
				 
				 for(Aparat item  : aparate) {
					 item.afisare();
				 }
				 
				 System.out.println("Introduceti numarul aparatului pe care vreti sa il vizualizati");
				 int nr = scanner.nextInt();
				 
				 aparate.get(nr-1).afisare_alerte();
				 
			}
				
			
			System.out.println("Enter p/a/i (Press o for exit):"); 
			l = scanner.next().charAt(0);
			scanner.nextLine();
		  }
		  
	  scanner.close();
	  System.out.println("Multumim de vizita!"); 
		
		
	}
}
