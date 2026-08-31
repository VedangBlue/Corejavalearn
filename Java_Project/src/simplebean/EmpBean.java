package simplebean;

public class EmpBean {

	/*
	 Java Bean is concept where we store values inside the variable indirectly with the help of setter and getter
	 
	 SETTER METHOD: is used to store values inside the variable
	 GETTER METHOD: is used to get or print values from the variable
	 
	 SETTER METHOD: METHOD WITH PARAMETERS
	 GETTER METHOD: METHOD WITHOUT VOID
	 
	 Java beans make the code more secure
	 */
	
	
	  private int empid;
	  private String empname;
	  private double empsal;
	  
	  //SETTER METHOD
	  public void setEmpid(int empid) {
		  this.empid = empid;
	  }
	  
	  //GETTER METHOD
	  public int getEmpid() {
		  return empid;
	  }
	  
	  public void setEmpname(String empname) {
		  this.empname= empname;
	  }
	  
	  public String getEmpname() {
		  return empname;
	  }
	  
	  public void setEmpsal(double empsal) {
		  this.empsal=empsal;
	  }
	  
	  public double getEmpsal() {
		  return empsal;
	  }
	  
	  
	  
	  
	  
}
