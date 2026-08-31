package for_loop1;

import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		int num, fact = 1;
		System.out.println("Enter your number: ");
		
		num= sc.nextInt();
		
		for(int i=1;i<=num;i++) 
		{
			 fact = fact*i;
		}
		System.out.println("Factorial of "+num+" is "+fact);
		/*
		Assign no3 
		a[]={15,67,34,98,101,200}
		Find Maxi value from the array
		
		Assign no4
		1 is odd 
		2 is even
		...10
		*/
	}

}
