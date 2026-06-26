package practices;

public class Stringdemo {
	public static void main(String args []) {
		String text = "hello world!";
		
		System.out.println(text);
		System.out.println(text.length());
		System.out.println(text.toUpperCase());
		System.out.println(text.toLowerCase());
		System.out.println(text.substring(3));
		System.out.println(text.substring(4,7));
		System.out.println(text.substring(3));
		System.out.println(text.replace("world " , "duniya"));
		System.out.println(text.indexOf("wor"));
		
		
		String s1 = "java";
		String s2= "java";
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s1.equals(s2));
		
		
	}

}
