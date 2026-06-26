package practices;

abstract class pay {
	 abstract void upipayment(); 
	
}
class UPIpay extends pay {
	void upipayment() {
		System.out.println("money is paid successfully");
	}
}

abstract class start {
	 abstract void working(); 
	
}
class machine extends start {
	void working() {
		System.out.println("machine is working");
	}
}
 

public class abstrct {
	public static void main(String args []) {
		pay c= new UPIpay();
		//teacher t = new teacher();
		c.upipayment();
		start t = new machine();
		t.working();
		
		
	}

}
