package proiect;
import java.util.ArrayList;

public class Date {
	private String data;
	private TipDate tip;
	private Aparat aparat;
	private ArrayList <Double> nr;
	
	public Date(String d, TipDate t, Aparat a,ArrayList <Double> n) {
		data = d;
		tip = t;
		aparat = a;
		nr = n;	
	}
	
	
	public void afisare(){
		System.out.println(tip + ", " + data);
		System.out.println(aparat.getTip() + ", an " + aparat.getVechime());
		System.out.println(nr);
		
	}
	
	public TipDate getTipDate() { return tip; }
	public Aparat getAparat() { return aparat; }
	public ArrayList <Double> getNr() { return nr; }
	
}
