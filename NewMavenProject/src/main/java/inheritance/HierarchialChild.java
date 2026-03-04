package inheritance;

public class HierarchialChild extends HierararchialParent{
	
	public void printChild1() {
		System.out.println("This is a method in child 1");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HierarchialChild obj1 = new HierarchialChild();
		obj1.printParent();
		obj1.printChild1();
	}

}
