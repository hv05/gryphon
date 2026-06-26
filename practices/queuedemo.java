package practices;

import java.util.*;
public class queuedemo {
	public static void main(String args []) {
		Stack<String> book = new Stack<>();
		book.add("java");
		book.add("c++");
		book.add("c");
		book.add("python");
		
		
		System.out.println(book);
		System.out.println(book.size());
		System.out.println(book.pop());
		book.set(1, "react");
		System.out.println(book);
		System.out.println(book.size());
		
	}

}
