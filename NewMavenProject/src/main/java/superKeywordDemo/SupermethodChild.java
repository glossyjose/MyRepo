package superKeywordDemo;

public class SupermethodChild extends SuperMethodParent{
	public void print()
	{
		System.out.println("this is a child class method");
		super.display();
		super.getDetails();
		this.show();
	}
	
	public void show()
	{
		System.out.println("This is another child class method");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SupermethodChild obj1 = new SupermethodChild();
		obj1.print();
		//obj1.display();
	}

}
