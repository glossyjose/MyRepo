package inheritance;

public class MultiLevelChild extends MultiLevelIntermediate{
	public void printChild()
	{
		System.out.println("This is a method in child class");
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultiLevelChild obj1 = new MultiLevelChild();
		obj1.printChild();
		obj1.printIntermediate();
		obj1.printParent();
	}

}
