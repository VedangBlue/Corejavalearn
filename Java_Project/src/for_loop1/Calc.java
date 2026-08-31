package for_loop1;

import java.util.Scanner;

public class Calc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		int a,b,i ;
		System.out.println("Enter your first number: ");
		a= sc.nextInt();
		
		System.out.println("Enter your Second number: ");
		b= sc.nextInt();
		
		System.out.println("Enter (1 for addition)(2 for substraction)(3 for multiplication )(4 for divison) operation to perform: ");
		
		i=sc.nextInt();
		
		switch(i) {
		case 1:
			System.out.println("Your answer is: " +(a+b));
			break;
		case 2:
			System.out.println("Your answer is: " +(a-b));
			break;
		case 3:
			System.out.println("Your answer is: " +(a*b));
			break;
		case 4:
			System.out.println("Your answer is: " +(a/b));
			break;	
		default:
			System.out.println("Invalid Choice..");
			break;
		}
				
	}

}
