package for_loop1;

import java.util.Scanner;

public class Table {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i, num;
		System.out.println("Enter your number to print its table:");
		Scanner sc = new Scanner(System.in);
		
		num = sc.nextInt();
		
		for(i=1; i<=10; i++) {
			System.out.println(num + " * " +  i  + " = " + i*num);
		}
	}

}
