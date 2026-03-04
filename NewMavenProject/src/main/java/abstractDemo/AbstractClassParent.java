package abstractDemo;

public abstract class AbstractClassParent {

	public AbstractClassParent()
	{
		System.out.println("Inside Parent constructor");
	}
	
	public AbstractClassParent(String name)
	{
		System.out.println("name is :" +name);
	}
	
	public abstract void abstractMethod();
	
	public abstract int display(int a);
	
	public void normalMethod()
	{
		System.out.println("Inside Normal method");
	}
	
	
}
