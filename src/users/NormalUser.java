package users;

public class NormalUser extends Person {

	public NormalUser(String username) {
		super(username);
	}

	@Override
	public void Role() {
		System.out.println("Welcom to user"+Username);
	}
}