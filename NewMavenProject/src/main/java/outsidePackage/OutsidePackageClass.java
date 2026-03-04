package outsidePackage;

import accessModifier.AccessSpecifierChild;

public class OutsidePackageClass extends AccessSpecifierChild{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		OutsidePackageClass obj2 = new OutsidePackageClass(); 
		obj2.protectMethod(); //protectMethod() method can be accessed using child class object
		obj2.publicMethod();
		AccessSpecifierChild obj3 =new AccessSpecifierChild(); 
	
	}

}
