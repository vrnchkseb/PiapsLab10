public class Participation {
	private int _hours;
	public ResearchAssociate _unnamed_ResearchAssociate_;
	private Project _project;

	public Participation(Project aProject, int aHours) {
		this._project = aProject;
		this._hours = aHours;
		aProject._unnamed_Participation_.add(this);
	}

	public Project getProject() {
		return this._project;
	}

	public int getHours() {
		return this._hours;
	}
}
