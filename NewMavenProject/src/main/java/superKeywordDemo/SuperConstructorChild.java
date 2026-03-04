package superKeywordDemo;

public class SuperConstructorChild extends SuperConstructorParent{

	public SuperConstructorChild()
	{
		super(34);
		System.out.println("This is a child class constructor");
		
	}
	public SuperConstructorChild(int b)
	{

		System.out.println("This is another child class parameterized constructor" +b);
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SuperConstructorChild obj1 = new SuperConstructorChild(); //it will call both the constructors 
		SuperConstructorChild obj2 = new SuperConstructorChild(34);
	}

}


//what happens if super(34) is called after print statement