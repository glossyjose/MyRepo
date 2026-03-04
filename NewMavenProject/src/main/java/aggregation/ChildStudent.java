package aggregation;

public class ChildStudent {
	String studName;
	String subject;
	ParentAddress ref2;
	public ChildStudent(String studName, String subject,ParentAddress ref2)
	{
		this.studName=studName;
		this.subject=subject;
		this.ref2=ref2;
	}
	
	public void getDetails()
	{
		System.out.println("Student Name is : " +studName);
		System.out.println("Subject is : " +subject);
		System.out.println("House number is : " +ref2.houseNum);
		System.out.println("City is : " +ref2.city);
		
	}
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ParentAddress obj1 = new ParentAddress(112,"Kollam");
		ChildStudent obj2 = new ChildStudent("Hari", "Malayalam", obj1);
		obj2.getDetails();
		

	}

}
