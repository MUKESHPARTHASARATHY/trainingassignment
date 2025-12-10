package basicprogram;
class Employee{
	int eNo=100;
	String eName="MUKESH";
	 
    void displayEmployee() {
    	System.out.println("Emp No:"+eNo+"Emp Name:"+eName);
    }
}
class Manager extends Employee{
	float variablePay=35000.45f;
	void displayManager() {
		System.out.println("Emp No:"+eNo+"Emp Name:"+eName+"Emp Pay:"+variablePay);
	}
}

public class inheritance {
	public static void main(String[] args) {
		Manager m1= new Manager();
		m1.displayManager();
	}

}
