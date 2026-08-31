package StudentDetails;

import java.util.Scanner;

public class StudClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudBean sb = new StudBean();
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Roll No: ");
		sb.setStudrollno(sc.nextInt());
		System.out.println("Enter NAME: ");
		sb.setStudname(sc.next());
		System.out.println("Enter Fees: ");
		sb.setStudfee(sc.nextDouble());
		
		System.out.println("STUD ROLL NO: "+sb.getStudrollno());
		System.out.println("STUD NAME: "+sb.getStudname());
		System.out.println("STUD FEE: "+sb.getStudfee());
		
		
		/*
		 
		 DeviceBean
		 deviceID
		 deviceName
		 deviceOS
		 kernalVersion
		 Manf_Date
		 IMEI_Code
		 RAM_Details
		 DeviceType
		 password
		 Confirm password
		 
		 */
				
	}

}
