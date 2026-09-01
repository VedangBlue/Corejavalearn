package beanwitharraylist;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Your values:(CourseID),(CourseName),(CourseFees)");
		CourseBean cb = new CourseBean(sc.nextInt(),sc.next(),sc.nextDouble());
		//this data is used for  storing in private variable
		
		ArrayList<CourseBean> a = new ArrayList<CourseBean>();
		//ArrayList is predefined class from java.util package
		
		//Following data will be stored in Arraylist
		a.add(cb);
		System.out.println("----------------------");
		System.out.println("Enter Your values:(CourseID),(CourseName),(CourseFees)");
		a.add(new CourseBean(sc.nextInt(),sc.next(),sc.nextDouble()));
		System.out.println("----------------------");
		System.out.println("Enter Your values:(CourseID),(CourseName),(CourseFees)");
		a.add(new CourseBean(sc.nextInt(),sc.next(),sc.nextDouble()));
		System.out.println("----------------------");
		Iterator<CourseBean> iter=a.iterator();
		//Iterator is predefined interface from java.util package
		
		//hasNext() is predefined method of iterator
		//it is used whether iterator has record stored or not
		
		while(iter.hasNext()) {
			System.out.println(iter.next());
		}
		
		
	}

}
