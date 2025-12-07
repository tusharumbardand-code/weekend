package part2;

public class User {

	String userName;
	int password;
	String bio;
	String email;
	
	User(String userName, int password, String email, String bio) {
		this(userName, password, email);
		this.bio = bio;
	}

	User(String userName, int password, String email) {
		this(userName, password);
		this.email = email;

	}

	User(String userName, int password) {
		
		this.userName = userName;
		this.password = password;
	}

	public void info() {
		System.out.println("Name : " + this.userName);
		System.out.println("Bio  : " + this.bio);
		System.out.println("Email: " + this.email);
		System.out.println("==========");
	}

}
