package devicedetails;

import java.util.Scanner;

public class DeviceMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		DeviceBean db = new DeviceBean();
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Device ID: ");
		db.setDeviceID(sc.nextInt());
		System.out.println("Device Name: ");
		db.setDeviceName(sc.next());
		System.out.println("Device OS: ");
		db.setDeviceOS(sc.next());
		System.out.println("Kernal Version: ");
		db.setKernalVersion(sc.next());
		System.out.println("Manufacture Date: ");
		db.setManf_Date(sc.next());
		System.out.println("IMEI Code: ");
		db.setIMEI_Code(sc.next());
		System.out.println("RAM Details: ");
		db.setRAM_Details(sc.nextInt());
		System.out.println("Device Tyoe:");
		db.setDeviceType(sc.next());
		System.out.println("Password:");
		db.setPassword(sc.next());
		System.out.println("Confirm Password: ");
		db.setConfirmPass(sc.next());
		
		if((db.getPassword()).equals(db.getConfirmPass())) {
			System.out.println("Password Set successfully!");
			System.out.println("------------------------------");
			System.out.println("Device ID: "+db.getDeviceID());
			System.out.println("Device Name: "+db.getDeviceName());
			System.out.println("Device OS: "+db.getDeviceOS());
			System.out.println("Kernal Version: "+db.getKernalVersion());
			System.out.println("Manufacture Date: "+db.getManf_Date());
			System.out.println("IMEI Code: "+db.getIMEI_Code());
			System.out.println("RAM Details: "+db.getRAM_Details()+"GB");
			System.out.println("Device Type: "+db.getDeviceType());
		}
		else
		{
			System.err.println("Enter your pass again");
			System.out.println("Confirm Password again: ");
			db.setConfirmPass(sc.next());
			 
			if((db.getPassword()).equals(db.getConfirmPass())) {
				System.out.println("Password Set successfully!");
				System.out.println("------------------------------");
				System.out.println("Device ID: "+db.getDeviceID());
				System.out.println("Device Name: "+db.getDeviceName());
				System.out.println("Device OS: "+db.getDeviceOS());
				System.out.println("Kernal Version: "+db.getKernalVersion());
				System.out.println("Manufacture Date: "+db.getManf_Date());
				System.out.println("IMEI Code: "+db.getIMEI_Code());
				System.out.println("RAM Details: "+db.getRAM_Details());
				System.out.println("Device Type: "+db.getDeviceType());
			}
			else {
				System.err.println("Limit Reached!!");
			}
		}
		
		 
		
		
		
	}

}
