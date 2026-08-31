package for_loop1;

import java.util.Scanner;


public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		//String is non primitive datatype
		
		//String is non primitive datatype
		//max length is 2^(32) -2
		String a="have a good day";
		String b="Have a Good Day";
		
		for(int i=0;i<a.length();i++) {
			System.out.println("Positon "+i+" Value "+a.charAt(i));
		}
		
		if(a.equals(b)) {
			System.out.println("Match Found");
		}
		else {
			System.out.println("Match Not Found");
		}
		
		if(a.equalsIgnoreCase(b)) {
			System.out.println("Match Found");
		}
		else {
			System.out.println("Match not found");
		}
		
		System.out.println("Enter your name: ");
//		String c = sc.nextLine();
		//next() is predefined method of scanner class
		//It is used to store only first word inside the variable
		
		///nextLine() is predefined method of Scanner class
		//It is used to store multiple words and paragraph inside the variable
		
//		System.out.println("Welcome "+c);
		
		String str="Kasa kay Mumbai";
		System.out.println(str.toUpperCase());
		System.out.println(str.toLowerCase());
		System.out.println(str.replace("Mumbai","Uran"));
		//replace() is a predefined method of string which is used to replace the old data with the new data
		
		String str1="        Hello Mumbai";
		System.out.println(str1);
		System.out.println(str1.trim());
		//trim() is a predefined method of  string which is used to remove blank spaces from
		
		/*
		 Assign 4: Pin verify
		 
		Enter your pin 
		234
		pin is invalid please try again
		345
		pin is invalid please try again
		456
		your acc is blocked..
		
		Assign 5: 
		Vowels Detect:
		only first letter
		 */
	}    

}
