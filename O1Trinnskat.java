package uke36;
import java.util.Scanner;

public class O1Trinnskat {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("*********************");
		System.out.print("Hva er lønnen din?: ");
		System.out.print("*********************");
		double lønn = scanner.nextDouble();
		double skatt = 0.0;
		

		if(lønn > 217400) {
			double nettolønn = Math.min(lønn, 306050) - 217401;
					skatt += nettolønn * 0.017; }
		
		if (lønn > 306050) {
				double nettolønn = Math.min(lønn, 697150) - 306050;
				skatt += nettolønn * 0.04; }
		 
		
		if (lønn > 697151) {
			double nettolønn = Math.min(lønn, 942400) - 697151;
			skatt += nettolønn * 0.137; }
		
			if (lønn > 942401) {
		double nettolønn = Math.min(lønn, 942401) - 697151;
		skatt += nettolønn * 0.137; }
	
			if (lønn > 942401) {
		double nettolønn = Math.min(lønn, 1410750) - 942401;
		skatt += nettolønn * 0.167; }
	
			if (lønn > 1410751) {
		double nettolønn = (lønn - 1410751);
		skatt += nettolønn * 0.177; }
		
		
			  System.out.printf("Income: %.2f kr%n", lønn);
			  System.out.print("*********************");
		      System.out.printf("Trinnskatt: %.2f kr%n", skatt);
		      System.out.print("*********************");
				
			
		
				  
				
			 
		
		scanner.close();
					
	}
}