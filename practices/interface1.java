package practices;

interface ATM {
	public void withdraw();
}

class axis implements ATM {
	public void withdraw() {
	System.out.println("withdraw successfully");
	}
	
}


public interface interface1 {
	public static void main(String args []) {
		axis a = new axis();
		a.withdraw();
		
	}

}
