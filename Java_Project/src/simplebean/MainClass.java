package simplebean;

public class MainClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EmpBean eb = new EmpBean();
		
		eb.setEmpid(101);
		eb.setEmpname("Vedang");
		eb.setEmpsal(20000.00);
		
		System.out.println("EMP ID: "+ eb.getEmpid());
		System.out.println("EMP NAME: "+ eb.getEmpname());
		System.out.println("EMP SAL: "+eb.getEmpsal());
	}

}
