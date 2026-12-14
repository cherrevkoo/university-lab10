public abstract class Employee {
	private final int ssNo;
	private final String name;
	private final String email;

	protected Employee(int ssNo, String name, String email) {
		throw new UnsupportedOperationException();
	}

	public String toString() {
		throw new UnsupportedOperationException();
	}

	public int getSsNo() {
		return this.ssNo;
	}

	public String getName() {
		return this.name;
	}
}