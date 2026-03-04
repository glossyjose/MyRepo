package accessModifier;

public class AccessSpecifierChild extends AccessSpecifier{
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		AccessSpecifierChild obj1=new AccessSpecifierChild();
		obj1.publicMethod();
		obj1.protectMethod();
		obj1.defaultMethod();
		//obj1.privateMethod(); privateMethod() from AccessSpecifier parent class is not visible in the child class
	}

}
