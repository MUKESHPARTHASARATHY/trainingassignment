package basicprogram;

public class finallyblock {
	public static void main(String[] args) {
		int[] a= {2,3,4,5};
		try {
			System.out.println(a[3]);
		}catch(ArithmeticException ae) {
			System.out.println("out of bound");
		}finally {
			System.out.println("okay bye");
		}
	}

}
