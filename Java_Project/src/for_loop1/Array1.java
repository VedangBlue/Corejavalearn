package for_loop1;

public class Array1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[]a= {10,32,3,64,55,63};

		for(int i=0;i<a.length;i++)
		
		{
			if(a[i]%2==0)
			{
				System.out.println(a[i]+" is Even No..");		
						
			}
			else {
				System.out.println(a[i]+" is Odd No..");
			}
		}
	}

}
