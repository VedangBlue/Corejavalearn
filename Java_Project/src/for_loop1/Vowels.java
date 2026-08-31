package for_loop1;

import java.util.Scanner;

public class Vowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter any word: ");
		
		String w = sc.next();
		
		if(w.charAt(0) == 'a' || w.charAt(0) == 'e'|| w.charAt(0) == 'i' || w.charAt(0) == 'o' || w.charAt(0) == 'u') {
			System.out.println("Vowel detected");
		}
		else if(w.charAt(0) == 'a' || w.charAt(0) == 'e'|| w.charAt(0) == 'i' || w.charAt(0) == 'o' || w.charAt(0) == 'u') {
			System.out.println("Vowel detected");
		}
		else {
			System.out.println("Vowel not detected");
		}

	}

}
