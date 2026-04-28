package pgm2;

public class Sales {
	public static String discount(double amount) {
		if(amount>=10000 && amount<=20000) {
			return "20% discount";
		}
		
		else if(amount>20000) {
			return "30% discount";
		}
		
		else {
			return "No discount";
		}
		
		
	}
}
