package basicprogram;
import java.util.Scanner;

public class emailpattern {
	public static void main(String[] args) {
		String emailpatt="[a-z][a-zA-Z0-9+-_.]+@[a-z]+\\.+[a-z]{2,7}";
		char check;
		do {
		System.out.println("enter a mail ID");
		Scanner sc=new Scanner(System.in);
		String email=sc.nextLine();
		if(email.matches(emailpatt)) 
			System.out.println("Valid email");
			
		else 
			System.out.println("Invalid");
		System.out.println("Do you want to continue y/n");
		check=sc.next().charAt(0);
		}while(check!='n');
		
	}

}
