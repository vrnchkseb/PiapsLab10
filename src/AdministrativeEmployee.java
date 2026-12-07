public class AdministrativeEmployee extends Employee {

	public AdministrativeEmployee(int aSsn, String aName, String aEmail) {
		super(aSsn, aName, aEmail);
	}

	public void printInfo() {
		super.printInfo();
		System.out.println("      должность: административный сотрудник");
	}
}
