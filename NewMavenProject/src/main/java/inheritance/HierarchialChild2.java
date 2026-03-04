package inheritance;

public class HierarchialChild2 extends HierararchialParent{

	public void printChild2() {
		System.out.println("This is a method in child2");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HierarchialChild2 obj2 = new HierarchialChild2();
		obj2.printParent();
		obj2.printChild2();
	}

}
