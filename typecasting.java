package basicprogram;

import java.util.Scanner;

public class typecasting {
	public static void main(String[] args) {
	   Scanner sc= new Scanner(System.in);
	   System.out.print("Enter the no. of elements in the array");
	   int n=sc.nextInt();
	   System.out.print("enter the elements of array");
	   int[] intarray = new int[n];
	   for(int i=0;i<n;i++) {
		   intarray[i]=sc.nextInt();
	   }
	   System.out.println("Enter the elements to be searched");
	   int search=sc.nextInt();
	   boolean found=false;
	   for(int i=0;i<n;i++) {
		   if(intarray[i]==search) {
			   System.out.println("the element"+ search + "is found at index"+ i);
			   found=true;
			   break;
		   }
	   
	   }
	   if (!found)
		   System.out.println("The element"+ search +" is not found");
	}	   
		
				
}


