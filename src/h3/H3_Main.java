package h3;

public class H3_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int max = 500;
		int fix = 300;
		int wartend = 350;
		boolean istVoll = false;
		
		int freiePlaetze = max - fix;
		
		if (freiePlaetze > 0 && wartend > 0) {
			int zuweisungen = Math.min(freiePlaetze, wartend);
			
			fix += zuweisungen;
			wartend -= zuweisungen;
			
		}
		istVoll = (fix == max);
		
		System.out.println("Ergebnis:");
		System.out.println("Fixplätze: " + fix);
		System.out.println("Warteliste: " + wartend);
		System.out.println("Ist voll: " + istVoll);
	}

}
