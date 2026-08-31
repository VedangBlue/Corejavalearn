package for_loop1;

import java.util.Scanner;

public class tesr {

	public static void main(String[] args) {
		
//		for(int i=1; i<=10;i++){
//			System.out.println("Coder"+i);
//		}

		//SCANNER 
//		int a;
//		System.out.println("Please enter one number");
//		Scanner sc = new Scanner(System.in);
//		
//		a =  sc.nextInt();
//		System.out.println("Value entered in a = " +a);
//		
		
		//Take two inputs and compare 
		
//		int a;
//		int b;
//		System.out.println("Enter 1st number:");
//		Scanner sc = new Scanner(System.in);
//		a = sc.nextInt();
//		System.out.println("Enter 2nd number:");
//		b = sc.nextInt();
//		
//		if(a>b) {
//			System.out.println(a+" is greater than "+b);
//		}
//		else {
//			System.out.println(a+" is smaller than "+b);
//		}
		
		
		//	FOR LOOP
		
//		int i, num;
//		System.out.println("Enter your number to print its table:");
//		Scanner sc = new Scanner(System.in);
//		
//		num = sc.nextInt();
//		
//		for(i=1; i<=10; i++) {
//			System.out.println(num + " * " +  i  + " = " + i*num);
//		}
		
//		*
//		**
//		***
//		****
//		*****
//		
//		for(int j=1; j<=5; j++) {
//			for(int i=1; i<=j;i++) {
//				System.out.print("*");
//			}
//			System.out.print("\n");
//		}
		
//	      * 
//	      *  * 
//	     *  *  * 
//	    *  *  *  * 
//	   *  *  *  *  * 
//		for(int j=1; j<=5; j++) {
//			for(int k=5;k>=j;k--) {
//				System.out.print(" ");
//			}
//			for(int i=1; i<=j;i++) {
//				System.out.print(" * ");
//			}
//			System.out.print("\n");
//		}
		
		for(int j=1; j<=5; j++) {
			for(int i=1; i<=j;i++) {
				System.out.print(" * ");
			}
			System.out.print("\n");
		}
		for(int j=1; j<=5; j++) {
			for(int i=4; i>=j;i--) {
				System.out.print(" * ");
			}
			System.out.print("\n");
		}
	
	}

}
