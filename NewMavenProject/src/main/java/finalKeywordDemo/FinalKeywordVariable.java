package finalKeywordDemo;

public class FinalKeywordVariable {

	public final void display()
	{
		System.out. println("Hello World");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final int var1 = 4;
		// var1=67; final variable cannot be changed
		System.out.println(var1);
	}

}
