package methodoverriding;

public class PolymorphisnChild extends PolymorphismParent{
	public void display()
	{
		super.display();
		System.out.println("This is a Child class method");
	}
	public int sum(int a, int b)
	{
		System.out.println(super.sum(56, 56));
		int sum = a+b;
		return sum;
	}
	
	@Override
	public void getDetails(int b) 
	{
		// TODO Auto-generated method stub
		super.getDetails(20); 
		System.out.println(b);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		PolymorphisnChild obj1 = new PolymorphisnChild();
		obj1.display();
		System.out.println(obj1.sum(3,10));
		obj1.getDetails(0);
		

	}
	

}
