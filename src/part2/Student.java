package part2;

public class Student {

	String name;
	int roll;
	String dept;
	static String school ;

	public Student(String name, int roll, String dept) {
		this.name = name;
		this.roll = roll;
		this.dept = dept;
	}
	
	public void printInfo() {
		System.out.println("NAME : " + this.name);
		System.out.println("ROLL : " + this.roll);
		System.out.println("DEPT : " + this.dept);
		System.out.println("SCHOOL: "+ this.school);
		System.out.println("================");
	}

}
