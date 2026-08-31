package for_loop1;

import java.util.Arrays;
import java.util.Scanner;

public class Prac1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);

		System.out.println("Core Java");
		
		//Arrays is collection of multiple ellements
		// 0,1,2,3,4
		
		int a[]= {12,3,4,5,6,78,8,9,67,34,78};
		
		System.out.println("Length: "+a.length);
		// Length is predefined function used to count total number of values inserted in array
//		
//		for(int i=0; i<a.length;i++) {
//			System.out.println("Position "+i+" Value "+a[i]);
//		}
//		
		
//		
//		int b[]=new int[4];
//		
//		System.out.println("Enter any 4 values: ");
//		
//		for(int i=0;i<b.length;i++) {
//			b[i]=sc.nextInt();
//		}
//		
//		for(int i=0;i<b.length;i++) {
//			System.out.println("Position "+i+" Value "+b[i]);
//		}
//		
		//With user input
		
		System.out.println("Enter the length: ");
		int h=sc.nextInt();
		
		int c[]=new int[h];
		
		System.out.println("Enter any "+h+" values: " );
		
		for(int i=0;i<c.length;i++) {
			c[i]=sc.nextInt();
		}
		
		System.out.println(Arrays.toString(c));
	}

}
