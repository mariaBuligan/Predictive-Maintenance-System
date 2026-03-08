package proiect;

public class Alerta {
	
	private Aparat aparat;
	private String mesaj;
	
	public Alerta(Aparat a, String m) {
		aparat = a;
		mesaj = m;
	}
	
	public void afisare() {
		System.out.println(mesaj);
	}

}
