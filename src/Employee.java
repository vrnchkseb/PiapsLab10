public abstract class Employee {
	private int _socialSecurityNumber;
	private String _name;
	private String _email;
	public University _employs;
	public Faculty _is_headed_by;

	public Employee(int aSsn, String aName, String aEmail) {
		this._socialSecurityNumber = aSsn;
		this._name = aName;
		this._email = aEmail;
	}

	public String getName() {
		return this._name;
	}

	public void printInfo() {
		System.out.println("  [" + this._socialSecurityNumber + "] " + this._name + " <" + this._email + ">");
	}
}
