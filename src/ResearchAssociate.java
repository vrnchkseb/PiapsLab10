import java.util.Vector;

public class ResearchAssociate extends Employee {
	private String _fieldOfStudy;
	private Vector<Institute> _institutes = new Vector<Institute>();
	private Vector<Participation> _participations = new Vector<Participation>();

	public ResearchAssociate(int aSsn, String aName, String aEmail, String aFieldOfStudy) {
		super(aSsn, aName, aEmail);
		this._fieldOfStudy = aFieldOfStudy;
	}

	public void attachToInstitute(Institute aInstitute) {
		this._institutes.add(aInstitute);
		aInstitute._is_attached_to.add(this);
	}

	public void joinProject(Project aProject, int aHours) {
		Participation participation = new Participation(aProject, aHours);
		participation._unnamed_ResearchAssociate_ = this;
		this._participations.add(participation);
		System.out.println(getName() + " участвует в проекте \"" + aProject.getName() + "\" (" + aHours + " ч.)");
	}

	public void printInfo() {
		super.printInfo();
		System.out.println("      должность: научный сотрудник, область: " + this._fieldOfStudy);
		for (Institute institute : this._institutes) {
			System.out.println("      кафедра: " + institute.getName());
		}
		for (Participation participation : this._participations) {
			System.out.println("      проект: " + participation.getProject().getName()
					+ ", часов: " + participation.getHours());
		}
	}
}
