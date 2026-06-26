package practices;
import java.util.*;
public class task1 {
     public static void main(String [] args) {
    	 Scanner sc = new Scanner(System.in);
    	 System.out.println("enter num: ");
    	 int num = sc.nextInt();
    	 if(num % 2 == 0) {
    		 System.out.println("num is even");
    	 } else {
    		 System.out.println("num is odd");
    	 }
    	 
    	 // add
    	 int sum =0;
    	 for(int i=0;i<=num;i++) {
    		 
    		 sum = sum +i; 
    		 
    	 }
    	 {

    		 System.out.println(sum);
    	 }
  
    	 for(int i=1;i<=num;i++) {
    		 System.out.println(num*i);
    	 }
     }
     
     
}
