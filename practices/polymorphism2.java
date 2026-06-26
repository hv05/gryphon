package practices;

class women {
	 void work() {
		System.out.println("women is working")	;
		}
	
}
class teacher extends women {
	void work() {
		System.out.println("work");
	}
}


public class polymorphism2 {
	public static void main(String args []) {
		women c= new women();
		teacher t = new teacher();
		c.work();
		t.work();
		
	}

}
