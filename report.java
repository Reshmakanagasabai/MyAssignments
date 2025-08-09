package week1.day1;
class student {
	String studentName = "Reshma";
	String rollNo = "20bcb4036";
	String collegeName = "MKCE";
	float marksScored =95;
	float cgpa = 82;
	public void print() {
		System.out.println(studentName+"\n"+rollNo+"\n"+collegeName+"\n"+marksScored+"\n"+cgpa);
			
	}
}
public class report {

	public static void main(String[] args) {
		student obj = new student();
		obj.print();

	}

}
