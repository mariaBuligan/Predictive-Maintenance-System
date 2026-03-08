package proiect;
import java.util.LinkedList;
import java.util.Queue;

public class Aparat {

	private int vechime;
	private Persoana proprietar;
	private TipAparat tip;
	private Queue<Alerta> q = new LinkedList<>();
	
	public Aparat(int v, TipAparat t, Persoana p) {
		vechime = v;
		tip = t;
		proprietar = p;
	}
	
	public void addAlert(Alerta a) {
		q.add(a);
	}
	
	public void afisare() {
		System.out.println(tip + ", an " + vechime);
		
	
	}
	
	public void afisare_alerte(){
		
		System.out.println("Alertele Aparatului:");
		for(Alerta item:q) {
			item.afisare();
		}
	}
	
	public int getVechime() { return vechime; }
	public TipAparat getTip() { return tip; }
	public Persoana getProprietar() { return proprietar; }
	public Queue<Alerta> getAlerts() { return q; }
	
}
