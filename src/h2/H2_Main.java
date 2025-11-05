package h2;

public class H2_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int jahr = 1984;
		boolean schalt = false;
		
		if (jahr % 4 == 0) {
			schalt = true;
		}else {
				schalt = false;
			}if (jahr % 100 == 0) {
				schalt = false;
			}if (jahr % 400 == 0) {
				schalt = true;
			}
			
			if (schalt == true) {
			System.out.println("Das Jahr " + jahr + " ist ein Schaltahr ");
		
		}if (schalt == false) {
			System.out.println("Das Jahr " + jahr + " ist kein Schaltjahr");
		}
	}}




