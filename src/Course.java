
import java.io.Serializable;

public class Course implements Serializable {
	private int CRN;
	private String name;
	private int capacity;
	private Tree<Student> enrolled;
	private Queue<Student> waitingList;
	private int enrolledCount;

	public Course(int CRN, String name, int capacity) {
		this.CRN = CRN;
		this.name = name;
		this.capacity = capacity;
		this.enrolled = new Tree<>();
		this.waitingList = new LinkedQueue<>();
		this.enrolledCount = 0;
	}

	public void setCRN(int cRN) {
		CRN = cRN;
	}

	public int getCRN() {
		return CRN;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public Tree<Student> getEnrolled() {
		return enrolled;
	}

	public void setEnrolled(Tree<Student> enrolled) {
		this.enrolled = enrolled;
	}

	public void setWaitingList(Queue<Student> waitingList) {
		this.waitingList = waitingList;
	}

	public Queue<Student> getWaitingList() {
		return waitingList;
	}

	public int getEnrolledCount() {
		return enrolledCount;
	}

	public void setEnrolledCount(int enrolledCount) {
		this.enrolledCount = enrolledCount;
	}

	public void enrollStudent(Student s) {
		enrolled.insert(s.getId(), s);
		if(enrolled.search(s.getId())!=null)
		enrolledCount++;
	}

	public void dropStudent(int studentId) {
		boolean deleted = enrolled.delete(studentId);
		if (deleted) {
			enrolledCount--;
		}
	}
	
	
}