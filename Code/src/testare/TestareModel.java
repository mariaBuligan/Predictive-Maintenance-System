package testare;
import proiect.*;
import java.util.ArrayList;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TestareModel {

	@Test
	void testPredictie_vibratie() {
		Persoana p = new Persoana("Maria", "012");
		Aparat a1 = new Aparat(2010,TipAparat.Betoniera,p);
		Aparat a2 = new Aparat(2023,TipAparat.Macara,p);
		Aparat a3 = new Aparat(2015,TipAparat.Tractor,p);
		Aparat a4 = new Aparat(2018,TipAparat.Stivuitor,p);
		
		ArrayList<Double> d1 = new ArrayList<Double>(Arrays.asList(-1.5, 12.0, 10.0, 0.5, 1.8));
		ArrayList<Double> d2 = new ArrayList<Double>(Arrays.asList(3.4, 1.0, 2.0, -2.5, 1.8));
		ArrayList<Double> d3 = new ArrayList<Double>(Arrays.asList(5.5, -3.7, 2.0, 0.5, 1.8));
		ArrayList<Double> d4 = new ArrayList<Double>(Arrays.asList(6.0, -4.5, 5.2, 5.8, -6.5));
		
		Model m1 = new Model(TipModel.NN,"14.05.2024",TipDate.Vibratii,a1,d1);
		Model m2 = new Model(TipModel.NN,"14.05.2024",TipDate.Vibratii,a2,d2);
		Model m3 = new Model(TipModel.NN,"14.05.2024",TipDate.Vibratii,a3,d3);
		Model m4 = new Model(TipModel.NN,"14.05.2024",TipDate.Vibratii,a4,d4);
		
		assertFalse(m1.getPredictie());
		assertTrue(m2.getPredictie());
		assertFalse(m3.getPredictie());
		assertTrue(m4.getPredictie());
		
	}

	@Test
	void testPredictie_uzura() {
		Persoana p = new Persoana("Maria", "012");
		Aparat a1 = new Aparat(2010,TipAparat.Tractor,p);
		Aparat a2 = new Aparat(2015,TipAparat.Stivuitor,p);
		Aparat a3 = new Aparat(2023,TipAparat.Macara,p);
		Aparat a4 = new Aparat(2021,TipAparat.Betoniera,p);
		
		ArrayList<Double> d1 = new ArrayList<Double>(Arrays.asList(20231113d,20240215d,20241210d));
		ArrayList<Double> d2 = new ArrayList<Double>(Arrays.asList(20240803d,20241109d,20250410d));
		ArrayList<Double> d3 = new ArrayList<Double>(Arrays.asList(20230921d,20240524d,20241103d));
		ArrayList<Double> d4 = new ArrayList<Double>(Arrays.asList(20231209d,20240313d,20210315d));
		
		Model m1 = new Model(TipModel.NN,"14.05.2024",TipDate.Uzura,a1,d1);
		Model m2 = new Model(TipModel.NN,"14.05.2024",TipDate.Uzura,a2,d2);
		Model m3 = new Model(TipModel.NN,"14.05.2024",TipDate.Uzura,a3,d3);
		Model m4 = new Model(TipModel.NN,"14.05.2024",TipDate.Uzura,a4,d4);
		
		assertTrue(m1.getPredictie());
		assertFalse(m2.getPredictie());
		assertTrue(m3.getPredictie());
		assertFalse(m4.getPredictie());
		
	}

}
