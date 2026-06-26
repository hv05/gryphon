package practices;

abstract class atm {
	 abstract void withdraw(); 
	
}
class hdfc extends atm {
	void withdraw() {
		System.out.println("money is debited successfully");
	}
}


public class abstraction {
	public static void main(String args []) {
		atm c= new hdfc();
		//teacher t = new teacher();
		c.withdraw();
		
		
	}

}
