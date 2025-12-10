package basicprogram;


public class arthmetic {
	public static void  main(String[] args) {
		int[] a= {1,2,3};
		try {
			System.out.println(a[5]);
		}catch(ArrayIndexOutOfBoundsException e)  {
			System.out.println("Index out of bound");
			
		}
		System.out.println(a[2]);
		
	}

}
