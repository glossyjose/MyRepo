package methodoverriding;

public class PolymorphismParent {

	public void display()
	{
		System.out.println("This is a parent class method");
	}
	
	public int sum(int a, int b)
	{
		int sum = a+b;
		return sum;
	}
	
	public void getDetails(int a)
	{
		System.out.println(a);
	}
	

}
