package bankdetails;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		BankBean bb = new BankBean();
		
		System.out.println("Enter Bank ID:");
		bb.setBankID(sc.nextInt());
		System.out.println("Enter Bank Name:");
		bb.setBankName(sc.next());
		System.out.println("Enter Bank Location: ");
		bb.setBankLoc(sc.next());
		
		System.out.println("Bank ID: "+bb.getBankID());
		System.out.println("Bank Name: "+bb.getBankName());
		System.out.println("Bank Location: "+bb.getBankLoc());
		
		System.out.println("-------------------------------");
		
		AccountBean ab = new AccountBean();
		
		System.out.println("Enter Acc ID: ");
		ab.setAccID(sc.nextInt());
		System.out.println("Enter Acc Name: ");
		ab.setAccName(sc.next());
		ab.setBb(bb);
		
		System.out.println("Acc ID: "+ab.getAccID());
		System.out.println("Acc Name: "+ab.getAccName());
		System.out.println(ab.getBb());
		
		System.out.println("-------------------------------");
		
		CustomerBean cb = new CustomerBean();
		
		System.out.println("Enter Cust ID: ");
		cb.setCustID(sc.nextInt());
		System.out.println("Enter Cust Name: ");
		cb.setCustName(sc.next());
		System.out.println("Enter Bank Balance: ");
		cb.setBankBal(sc.nextDouble());
		cb.setBb(bb);
		
		System.out.println("Cust ID: "+cb.getCustID());
		System.out.println("Cust Name: "+cb.getCustName());
		System.out.println("Cust Bank Balance: "+cb.getBankBal());
		System.out.println(cb.getBb());
		
	}

}
