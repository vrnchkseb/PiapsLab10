import java.util.Vector;

public class Project {
	private String _name;
	private String _startDate;
	private String _endDate;
	public Vector<Participation> _unnamed_Participation_ = new Vector<Participation>();

	public Project(String aName, String aStartDate, String aEndDate) {
		this._name = aName;
		this._startDate = aStartDate;
		this._endDate = aEndDate;
	}

	public String getName() {
		return this._name;
	}

	public void printInfo() {
		System.out.println("Проект: " + this._name + " (" + this._startDate + " - " + this._endDate
				+ "), участников: " + this._unnamed_Participation_.size());
	}
}
