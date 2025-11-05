package h1;

public class H1_Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double guthaben = 1000;
		double monEingang = 345;
		int rating = 4;
		boolean warnhinweis = true;
		boolean negativ = false;

		if (guthaben < 0) {
			negativ = true;
		} else {
			negativ = false;
		}
		if (guthaben > 0) {
			rating += 3;
		} else if (guthaben == 0) {
			rating += 2;
		} else if (guthaben < 0) {
			if (Math.abs(monEingang) >= Math.abs(guthaben)) {
				rating += 1;
			} else if (Math.abs(monEingang) < Math.abs(guthaben)) {
				rating -= 1;
			}
			if ((guthaben < 0) && (Math.abs(monEingang) < Math.abs(guthaben)) && (rating < 0)) {
				warnhinweis = true;
			} else {
				warnhinweis = false;
			}
		}
		System.out.println("Du hast ein rating von " + rating + ", ein Guthaben von " + guthaben
				+ ", ein monatliches Einkommen von " + monEingang);
		 System.out.println("negativ: " + negativ);
	        System.out.println("rating: " + rating);
	        System.out.println("warnhinweis: " + warnhinweis);
	}
}
