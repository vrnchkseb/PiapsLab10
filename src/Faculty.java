import java.util.Vector;

public class Faculty {
	private String _name;
	public University _consists_of;
	private Vector<Institute> _institutes = new Vector<Institute>();
	private Employee _dean;

	public Faculty(String aName) {
		this._name = aName;
	}

	public void addInstitute(Institute aInstitute) {
		this._institutes.add(aInstitute);
		aInstitute._divided_into = this;
	}

	public void setDean(Employee aDean) {
		this._dean = aDean;
	}

	public void printInfo() {
		System.out.println("  Факультет: " + this._name
				+ ", декан: " + (this._dean != null ? this._dean.getName() : "не назначен"));
		for (Institute institute : this._institutes) {
			institute.printInfo();
		}
	}
}
