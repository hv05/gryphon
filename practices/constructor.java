package practices;

public class constructor {
      constructor() {
    	  System.out.println("employee name");
      } 
      constructor(String name) {
    	  System.out.println("employee name : "+ name);
      } 
      constructor(int a) {
    	  System.out.println("employee salary : " + a );
      } 
      public static void main(String [] args) {
    	  constructor obj1 = new constructor();
    	  constructor obj2 = new constructor("john");
    	  constructor obj3 = new constructor(22000);
    	 
      }
}
