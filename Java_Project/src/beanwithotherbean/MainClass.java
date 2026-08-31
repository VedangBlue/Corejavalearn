package beanwithotherbean;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in); 
		
		PersonBean p=new PersonBean();
		p.setPid(101);
		p.setName("Alex");
		
		System.out.println("Person ID: "+p.getPid());
		System.out.println("Person Name: "+p.getPname());
		
		ProfBean pr = new ProfBean();
		
		pr.setProfid(111);
		pr.setProfname("John");
		pr.setPb(p);
		
		System.out.println("Prof ID: "+pr.getProfid());
		System.out.println("Prof Name: "+pr.getProfname());
		System.out.println(pr.getPb());
		
		

	}

}
