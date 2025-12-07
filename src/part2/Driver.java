package part2;

public class Driver {

	public static void main(String[] args) {
		Student s1 = new Student("raju", 12, "IT");
		s1.school = "MIT";
		Student s2 = new Student("sham", 12, "IT");
		
		s2.school="JSPM";
		s1.printInfo();
		s2.printInfo();

	}

}
