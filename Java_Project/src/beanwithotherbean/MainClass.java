package beanwithotherbean;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in); 
		
		PersonBean p=new PersonBean();
		System.out.println("Enter Person's ID:");
		p.setPid(sc.nextInt());
		System.out.println("Enter Person's Name:");
		p.setName(sc.next());
		
		
		ProfBean pr = new ProfBean();
		System.out.println("Enter Prof ID:");
		pr.setProfid(sc.nextInt());
		System.out.println("Enter Prof Name:");
		pr.setProfname(sc.next());
		pr.setPb(p);
		
		System.out.println("Person ID: "+p.getPid());
		System.out.println("Person Name: "+p.getPname());
		
		System.out.println("----------------------------");
		System.out.println("Prof ID: "+pr.getProfid());
		System.out.println("Prof Name: "+pr.getProfname());
		System.out.println(pr.getPb());
		
		

	}

}
