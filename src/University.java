import java.util.Vector;

public class University {
	private String _name;
	private int _numberOfEmployees;
	private Vector<Faculty> _faculties = new Vector<Faculty>();
	private Vector<Employee> _employees = new Vector<Employee>();

	public University(String aName) {
		this._name = aName;
		this._numberOfEmployees = 0;
	}

	public void addFaculty(Faculty aFaculty) {
		this._faculties.add(aFaculty);
		aFaculty._consists_of = this;
	}

	public void hireEmployee(Employee aEmployee) {
		this._employees.add(aEmployee);
		aEmployee._employs = this;
		this._numberOfEmployees++;
	}

	public int getNumberOfEmployees() {
		return this._numberOfEmployees;
	}

	public void printInfo() {
		System.out.println("Университет: " + this._name);
		System.out.println("Количество сотрудников: " + this._numberOfEmployees);
		for (Faculty faculty : this._faculties) {
			faculty.printInfo();
		}
		System.out.println("Сотрудники:");
		for (Employee employee : this._employees) {
			employee.printInfo();
		}
	}
}
