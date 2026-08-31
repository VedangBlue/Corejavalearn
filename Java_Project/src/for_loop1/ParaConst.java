package for_loop1;

public class ParaConst {
	
	ParaConst(int a, int b){
		System.out.println("ADDITION: "+(a+b));
	}
	
	public void sub(int a, int b) {
		System.out.println("SUB: "+(a-b));
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ParaConst ps = new ParaConst(10,5);
		ps.sub(20,10);
	}

}
