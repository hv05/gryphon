package practices;

public class Student {
	 Student(){
  	  System.out.println("hello world");
    } 
	Student(String name) {
  	  System.out.println("hello "+ name);
    } 
	Student(int age) {
  	  System.out.println(age );
    } 
    public static void main(String [] args) {
  	 Student obj1 = new Student();
  	Student obj2 = new Student("john");
  	Student obj3 = new Student(22);
  	 
    }
}
