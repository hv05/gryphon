package practices;

class parent {
	public void plot() {
		System.out.println("house");
	}
}
class sister extends parent {
	public void car() {
		System.out.println("BMW");
	}
}
 
public class Brother extends parent {
	public static void main(String args []) {
		Brother obj = new Brother();
		obj.plot();
		sister obj2 = new sister();
		obj2.car();
		
	}

}
