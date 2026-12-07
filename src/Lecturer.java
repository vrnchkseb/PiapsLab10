import java.util.Vector;

public class Lecturer extends ResearchAssociate {
	private Vector<Course> _courses = new Vector<Course>();

	public Lecturer(int aSsn, String aName, String aEmail, String aFieldOfStudy) {
		super(aSsn, aName, aEmail, aFieldOfStudy);
	}

	public void teachCourse(Course aCourse) {
		this._courses.add(aCourse);
		aCourse._teaches.add(this);
	}

	public void printInfo() {
		super.printInfo();
		System.out.println("      преподаватель, курсы:");
		for (Course course : this._courses) {
			course.printInfo();
		}
	}
}
