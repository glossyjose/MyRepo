package interfacePackage;

public class InterfaceChild implements InterfaceParent{

	@Override
	public void display() {

		System.out.println("Inside abstract method");
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		InterfaceParent obj = new InterfaceChild(); //reference of interface class 
		obj.display();
		obj.show();
		InterfaceParent.print();
		System.out.println(var1 + var2);
	}

}
