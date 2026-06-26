package practices;


 class grandfather {
	public void plot() {
		System.out.println("house");
	}
}
class father extends grandfather {
	public void car() {
		System.out.println("BMW");
	}
}



public class son extends father {
	public static void main(String args []) {
		son joy = new son();
	   joy.plot();
	   joy.car();
	}
	 
	

}
