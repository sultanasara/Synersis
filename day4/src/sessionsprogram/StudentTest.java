package sessionsprogram;
class Student{
	
	private int sid;
	private String name;
	private double percent;
	
	
	
	public Student(int sid, String name, double percent) {
		setSid(sid);
		this.sid = sid;
		this.name = name;
		this.setPercent(percent);  ///validate here also since v will assign values with this only
	}
	
	public double getPercent() {
		return percent;
	}
	public void setPercent(double percent) {
		if (percent>0 && percent <=100) {
			this.percent = percent;
		}
		else
			System.out.println(percent+" is not a valid percentage to take.");
	}
	public int getSid() {
		return sid;
	}
	public void setSid(int sid) {
		if (sid > 0)
            this.sid = sid;
        else
            System.out.println("Invalid student id");
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	@Override
	public String toString() {
		return "Student [sid=" + sid + ", name=" + name + ", percent=" + percent + "]";
	}
	
	
}

public class StudentTest {

	public static void main(String[] args) {
		Student s=new Student(101,"Sara",85);
		System.out.println(s);
	}
}
