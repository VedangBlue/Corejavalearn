package for_loop1;

public class while_dowhile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("--WHILE LOOP---------");
		
		int a=1;
		
		while(a<=10)
		{
			System.out.println(a);
			a++;
		}
		
		System.out.println("--DO WHILE LOOP---------");
		
		int b=1;
		
		do {
			System.out.println(b);
			b++;
		}
		while(b<=10);
		
		System.out.println("--FOR LOOP---------");

		for(int i=10; i>=1; i--) {
			System.out.println(i);
		}
	}

}
