public class Faculty {
	private final String name;
	private final Employee dean;
	private final java.util.ArrayList<Institute> institutes;

	public Faculty(String name, Employee dean, List<Institute> institutes) {
		throw new UnsupportedOperationException();
	}

	public List<Institute> getInstitutes() {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public Employee getDean() {
		return this.dean;
	}
}