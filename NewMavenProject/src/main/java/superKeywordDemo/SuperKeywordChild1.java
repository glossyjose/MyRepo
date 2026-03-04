package superKeywordDemo;

public class SuperKeywordChild1 extends SuperKeywordParent1 {
	String color = "Blue";
	
	public void display()
	{
		System.out.println(super.color); //Calling parent class instance variable using 'super' keyword
		System.out.println(color);  //instance variable of same child class can be called without object from the instance method
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SuperKeywordChild1 obj = new SuperKeywordChild1();
		System.out.println(obj.color); //calling same class instance variable from main method using object
		obj.display();
	}

}
