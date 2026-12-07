import java.util.Vector;

public class Institute {
	private String _name;
	private String _address;
	public Faculty _divided_into;
	public Vector<ResearchAssociate> _is_attached_to = new Vector<ResearchAssociate>();

	public Institute(String aName, String aAddress) {
		this._name = aName;
		this._address = aAddress;
	}

	public String getName() {
		return this._name;
	}

	public void printInfo() {
		System.out.println("    Кафедра: " + this._name + " (" + this._address + "), научных сотрудников: "
				+ this._is_attached_to.size());
	}
}
