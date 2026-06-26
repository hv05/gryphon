package practices;


public class student1 {
	private String Name;
	private String course;
	private int roll;
	public void setName(String Name) {
		this.Name = Name;
	}
	public String getName() {
		return Name;
	}
	public void setroll(int roll) {
		this.roll = roll;
	}
	public int getroll() {
		return roll;
	}
	
	
	public void setcourse(String course) {
		this.course = course;
	}
	public String getcourse() {
		return course;
	}
	
	public static void main(String args []) {
		student1 s= new student1();
		s.setName("jay");
		s.setroll(22);
		s.setcourse("java");
		
		System.out.println(s.getName());
		System.out.println(s.getroll());
		System.out.println(s.getcourse());
	}

}

