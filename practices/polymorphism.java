package practices;

class calculator {
	public void add(int a, int b) {
		System.out.println(a+b)	;
		}
	public void add(int a, int b , int c) {
		System.out.println(a+b+c)	;
		}
}


public class polymorphism {
	public static void main(String args []) {
		calculator c= new calculator();
		c.add(2, 4);
		c.add(2, 3,4);
		
	}

}
