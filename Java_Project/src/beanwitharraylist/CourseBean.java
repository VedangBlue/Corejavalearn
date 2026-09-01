package beanwitharraylist;

public class CourseBean {
	
		private int cousreid;
		private String coursename;
		private double coursefees;
		
		//JavaBeans with Arraylist
		
		// a[] = {12,4,55,5,6,7};
		
		// CourseID		CourseName		CourseFees
	//		101				Java			23000
		
		//Parameterized Constructor is acting like setter method
		public CourseBean(int cousreid, String coursename, double coursefees) {
			this.cousreid = cousreid;
			this.coursename = coursename;
			this.coursefees = coursefees;
		}
		
		//toString is acting like getter method
		@Override
		public String toString() {
			return "CourseBean [cousreid=" + cousreid + ", coursename=" + coursename + ", coursefees=" + coursefees
					+ "]";
		}
		
		

}
