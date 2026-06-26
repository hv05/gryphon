package practices;

public class exception {
	
	public static void main(String args []) {
		int x =10;
		int y = 0;
		try {
			System.out.println(x/y);
		} catch(Exception e) {
		System.out.println("can not divide by zero");
		}
	}

}
