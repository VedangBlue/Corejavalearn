package for_loop1;

public class Constructor {
	
	//Constructor name should be same as that of class name
	//Constructor does not have any return value
	//we can create only one constructor in same class
	
	//Constructor are of 2 types:
	//1.Default Constructor
	//2.Parameterized Constructor
	
	Constructor(){
		int a=5, b=10;
		System.out.println("Addition "+(a+b));
	}
	
	public static void sub() {
		int a=10,b=5;
		System.out.println("SUB IS "+(a-b));
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Constructor c = new Constructor();
		sub();
	}

}
