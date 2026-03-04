package abstractDemo;

public class NormalChild extends AbstractClassParent{
	
	NormalChild()
	{
		super();
		System.out.println("Inside child constructor");
	}

	@Override
	public void abstractMethod() {
		// TODO Auto-generated method stub
		System.out.println("Inside abstract method");
		
	}
	@Override
	public int display(int a) {
		// TODO Auto-generated method stub
		
		return a;
	}
	
	public void childClassMethod()
	{
		System.out.println("Inside Child class method");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AbstractClassParent obj = new NormalChild(); //reference of abstract class
		NormalChild obj1 = new NormalChild();
		obj.abstractMethod();
		System.out.println(obj.display(245));
		obj.normalMethod();
		obj1.childClassMethod();
		
		
		
	}




}
