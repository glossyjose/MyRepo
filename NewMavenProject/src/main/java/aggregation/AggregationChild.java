package aggregation;

public class AggregationChild {
	int ID;
	String subject;
	AggregationParent ref;
	
	
	public AggregationChild(String subject, int ID, AggregationParent ref)
	{
		this.ID=ID;
		this.subject=subject;
		this.ref=ref;
	}
	
	public void display()
	{
		System.out.println("subject is :" +subject);
		System.out.println("ID is :"+ID);
		System.out.println(ref.name);
		System.out.println(ref.age);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AggregationParent obj = new AggregationParent("RAM", 21);
		
		AggregationChild obj1 =new AggregationChild("English", 5643, obj);
		obj1.display();
		System.out.println(obj.name);
		
		

	}

}
