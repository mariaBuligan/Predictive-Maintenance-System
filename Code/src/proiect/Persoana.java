package proiect;
import java.util.ArrayList;

public class Persoana {
	
	private String nume;
	private String telefon;
	private ArrayList <Aparat> ap;
	
	public Persoana(String n, String tel) {
		nume  = n;
		telefon = tel;
		ap = new ArrayList<>();
	}
	
	public void addAparat(Aparat a) {
		ap.add(a);
		
	}
	
	public void afisare() {
		System.out.println("Nume: " + nume + ", " + telefon);
		
		for(Aparat item:ap) {
			item.afisare();
		}
	}
	
	public String getTel() { return telefon;}
	public ArrayList <Aparat> getAparate() { return ap; }
	
	
	
	
}
