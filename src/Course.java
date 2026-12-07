import java.util.Vector;

public class Course {
	private int _id;
	private String _name;
	private int _weeklyHours;
	public Vector<Lecturer> _teaches = new Vector<Lecturer>();

	public Course(int aId, String aName, int aWeeklyHours) {
		this._id = aId;
		this._name = aName;
		this._weeklyHours = aWeeklyHours;
	}

	public String getName() {
		return this._name;
	}

	public void printInfo() {
		System.out.println("        курс #" + this._id + " " + this._name + ", " + this._weeklyHours + " ч/нед.");
	}
}
