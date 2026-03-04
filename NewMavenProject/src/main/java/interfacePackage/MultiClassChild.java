package interfacePackage;

public class MultiClassChild implements MultiInterfaceParent1, MulitInterfaceParent2{

	@Override
	public void show() {
		// TODO Auto-generated method stub
		System.out.println("Inside Interface parent 2 method");
	}

	@Override
	public void display() {
		// TODO Auto-generated method stub
		System.out.println("Inside Interface parent 1 method");
	}
	

	@Override
	public void print() {
		// TODO Auto-generated method stub
		System.out.println("Interface parent 1");
		System.out.println("Interface parent 2");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultiClassChild obj = new MultiClassChild();
		obj.display();
		obj.show();
		obj.print();

	}

}
