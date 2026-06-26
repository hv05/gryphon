package practices;

import java.util.*;
public class task2 {
      int square(int num) {
    	  return num * num;
      }
      
       task2(String name ) {
    	  System.out.println(name);  
      }
       task2(int age ) {
     	  System.out.println(age);  
       }
       public static void main(String args []) {
     	  Scanner sc = new Scanner(System.in);
     	  int num = sc.nextInt();
     	   num *=num;
     	   System.out.println("the square of num is "+num);
     	   task2 obj1 = new task2("john");
     	  task2 obj2 = new task2(22);
     	  if(num % 2 == 0 ) {
     		  System.out.println("num is even : " + num);
     	     
       } else {
    	   System.out.println("num is odd : " + num);
       }
       
       }
}
