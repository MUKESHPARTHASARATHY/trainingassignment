package basicprogram;

public class multexp {
	public static void main(String[] args)       {
		int a=16,b=2,c=0;
		int[] arr= {1,2,3,4};
		
		try {
			c=a/b;
			throw new ArrayIndexOutOfBoundsException();
			
			
		}catch(ArithmeticException ae) {
			System.out.println("divide by zero error");
		}catch(Exception e) {
			e.printStackTrace();
			
		}
	}

}
