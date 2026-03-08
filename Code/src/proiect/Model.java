package proiect;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Model extends Date {
	
	private TipModel model;
	private boolean predictie;
	
	public Model(TipModel m, String d, TipDate t, Aparat a,ArrayList <Double> n) {
		super(d,t,a,n);
		model = m;
		
		switch(t) {
			case TipDate.Temperatura :
				predictie = Predictie_temp(n);
				break;
			case TipDate.Vibratii:
				predictie = Predictie_vibratie(n);
				break;
			case TipDate.Uzura:
				predictie = Predictie_uzura(n);
				break;		
		}
	    
	}
	
	public boolean Predictie_temp(ArrayList <Double> nr) {
		
		 String mesaj;
			 for(Double num: nr) {
				 if(num > 309 ) {
					 mesaj = "Temperatura a depasit limita de 309 C: " + num + ". Schimbati sistemul de racire! \n"; 
					 createAlert(mesaj);
					 return true;
				 }else if(num < 307 ) {
					 mesaj = "Temperatura este sub limita admisa de 307 C: " + num + ". Procesul nu mai poate functiona cum trebuie, temperaatura fiind neadecvata! \n";
					 createAlert(mesaj);
					 return true;
				 }
			 }
		 return false; 
	}

	public boolean Predictie_vibratie(ArrayList <Double> nr) {
		 String mesaj;
		 Double sum = 0.0;
		 
		 for(Double num: nr) {
			 sum += Math.abs(num);
		 }
		 
		 double avg = sum/nr.size();
		 
		 
		 if(this.getAparat().getTip() == TipAparat.Stivuitor || this.getAparat().getTip() == TipAparat.Tractor) {
			 if(Math.abs(avg) > 5) {
				 mesaj = "Vibratiile nu sunt in intervalul standard de siguranta de ±5 mm. S-a masurat o medie de " + avg + ". Luati masurile necesare de precautie!\n";
				 createAlert(mesaj);
				 return true;
			 }
		 }else {
			 if(Math.abs(avg) > 2) {
				 mesaj = "Vibratiile nu sunt in intervalul standard de siguranta de ±2 mm. S-a masurat o medie de " + avg + ". Luati masurile necesare de precautie!\n";
				 createAlert(mesaj);
				 return true;
			 }
		 }
		 
		 return false; 
	}
	
	public boolean Predictie_uzura(ArrayList <Double> nr) {
		 String mesaj;
		 LocalDate today = LocalDate.now();
	     LocalDate lastDate = LocalDate.of((int)(nr.get(nr.size() - 1) / 10000), (int)((nr.get(nr.size() - 1) /100) % 100), (int)(nr.get(nr.size() - 1) % 100));
	     long daysBetween = ChronoUnit.DAYS.between(today, lastDate);
	     daysBetween = Math.abs(daysBetween);
         
	     if(today.getYear() - this.getAparat().getVechime() < 5) {
	         if( daysBetween > 120) {
	        	 mesaj = "Au trecut " + daysBetween + " de la ultima verificare de mentenanta a aparatului. Limita admisa este de 120 de zile. Luati masurile necesare de precautie!\n";
	        	 createAlert(mesaj);
	        	 return true;
	         }
	     }else {
	    	 if( daysBetween > 90) {
	        	 mesaj = "Au trecut " + daysBetween + " de la ultima verificare de mentenanta a aparatului. Limita admisa este de 90 de zile. Luati masurile necesare de precautie!\n";
	        	 createAlert(mesaj);
	        	 return true;
	         }
	     }
	     return false;
	}
		
	public void createAlert(String mesaj) {
		Aparat ap = this.getAparat();
		Alerta a = new Alerta(ap,mesaj);
		ap.addAlert(a);
	}
	
	public void afisare() {
		String p;
		if(predictie == false) p = "-";
		else p = "EXISTA O ALERTA !!";
		
		super.afisare();
		System.out.println("Model: " + model + "-> " + p);
		
	}
	
	public boolean getPredictie() { return predictie; }

}
