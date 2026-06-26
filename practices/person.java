package practices;

class name {
	public void n() {
		System.out.println("joy");
	}
}
class course extends name {
	public void c() {
		System.out.println("java");
	}
}

public class person extends course {
	public static void main(String args []) {
		person joy = new person();
		   joy.n();
		   joy.c();
	}
}
