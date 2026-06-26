package practices;
import java.util.*;
public class stackdemo {
	public static void main(String args []) {
		Stack<String> book = new Stack<>();
		book.push("java");
		book.push("c++");
		book.push("c");
		book.push("python");
		
		System.out.println("books in stack : " + book);
		//System.out.println("top book : " + book.peek());
		System.out.println(" removed books : " + book.pop());
		System.out.println(" removed "
				+ "books  : " + book.pop());
		
		System.out.println("remaining stack : " + book);
		
	}

}
