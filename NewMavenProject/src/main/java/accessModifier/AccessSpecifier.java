package accessModifier;

public class AccessSpecifier {
	
	public void publicMethod()
	{
		System.out.println("Inside Public method");
	}
	
	private void privateMethod()
	{
		System.out.println("Inside private method");
	}

	protected void protectMethod()
	{
		System.out.println("Inside Protect method");
	}
	
	void defaultMethod()
	{
		System.out.println("Inside default method");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccessSpecifier obj = new AccessSpecifier();
		obj.publicMethod();
		obj.privateMethod();
		obj.protectMethod();
		obj.defaultMethod();

	}

}
