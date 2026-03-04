package interfacePackage;

public interface InterfaceParent {
	
	public static final int var1=5;
	int var2=10;
	
	public abstract void display();

	public static void print()
	{
		System.out.println("Inside static method");
	}

	default void show()
	{
		
		//var1=66; //final variable cannot be assigned
		//var2=20;  //this is also considered as final
		System.out.println("Inside default method");
	}
	
	
}
