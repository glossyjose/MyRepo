package inheritance;

public class SingleChild extends SingleParent{
	
	public void printChild()
	{
		System.out.println("This is a method in Child Class");
	}

	public void showMessage()
	{
		System.out.println("This is another method in Child Class");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SingleChild obj =new SingleChild();
		obj.printChild();
		obj.showMessage();
		obj.printParent();
		SingleParent obj2= new SingleParent(); //this is not required 
		obj2.printParent();
	}

}
