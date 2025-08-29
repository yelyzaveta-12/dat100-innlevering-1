package uke36;

import java.util.Scanner;

public class O2Karakterskala {
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		for (int i = 1; i <= 10; i++) { //loop for 10 students
			int heltall;
			
			while(true) {
				System.out.println("Student " + i + " angi heltall: ");
				heltall = scanner.nextInt();
				
				if (heltall >= 0 && heltall <= 100) {
				break;
				} else { 
				System.out.println("Ugyldige poengsummer - må leses inn på nytt");
				}
			}
			
				
			if (heltall >= 90) {
				System.out.println("A");
			} else if (heltall >= 80) {
				System.out.println("B");
			} else if (heltall >= 60) {
				System.out.println("C");
			} else if (heltall >= 50) {
				System.out.println("D");
			} else if (heltall >= 40) {
				System.out.println("E");
			} else {
				System.out.print("Karakter: F");
			}
			
			System.out.println();
		}
		
		
		scanner.close();
	
		
	}
}