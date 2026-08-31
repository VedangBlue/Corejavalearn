package for_loop1;

import java.util.Scanner;

public class CurrentCLass {

	/*
	 
	 Global variable- OR - Instance Variable: Variables which are declared outside the method but inside the class are called as Global Variable.
	 
	 Local variable: Variable which are declared inside the method but not inside the static method are called as local variable.
	 
	 Static variable: Variable which are declared with static keywords or declared inside the static methods or declared inside the main method are called as Static variable.
	 
	 */

	// Current Class is the class where we implement actual program
	// SUB CLASS is class where we only call those program
	
	int empid;
	String empname;
	double empsal;
	
	public void setEmpDetails() {
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter EMP ID:");
	empid=sc.nextInt();
	
	System.out.println("Enter EMP NAME:");
	empname=sc.next();
	
	System.out.println("Enter EMP SALARY:");
	empsal=sc.nextDouble();
	
	}
	
	public void getEmpDetails() {
		System.out.println("EMP ID: "+empid);
		System.out.println("EMP NAME: "+empname);
		System.out.println("EMP SALARY: "+empsal);
	}
	
	

}
