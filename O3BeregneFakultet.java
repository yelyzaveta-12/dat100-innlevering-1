package uke36;
import java.util.Scanner;

public class O3BeregneFakultet {
	public static void main(String[] args) {
		
		//Oppgave O3 - Beregne Fakultet
		//Lag et program som leser inn et heltall n > 0,
		//beregner verdien n! (n fakultet) og skriver verdien til n! ut på skjermen,
		//der n! = 1*2*3* … *(n-1)*n.
		
		Scanner scanner = new Scanner(System.in);
		int n = 0;
		
		System.out.print("Skrive et heltall som er store an 0: ");
		n = scanner.nextInt(); 
		
		
		 if (n > 0) {
	            long fakultet = 1; 

	            
	            for (int i = 1; i <= n; i++) {
	                fakultet *= i;
	            }

	            System.out.println(n + "! = " + fakultet);
	        } else {
	            System.out.println("Feil.");
	        }

	        scanner.close();
	    }
}