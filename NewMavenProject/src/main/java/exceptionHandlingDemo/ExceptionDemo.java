package exceptionHandlingDemo;

public class ExceptionDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*try {
		int var1 = 15;
		int div =var1/0;
		System.out.println(div); //java.lang.ArithmeticException:
		}
		
		catch(ArithmeticException ae) {
			System.out.println("Exception is handled");
		} 
		
		finally {
			System.out.println("Main code");
		}
		
		System.out.println("test");*/
		
		try {
		
		int arr [] = {1,2,3};
		System.out.println(arr[6]);  //java.lang.ArrayIndexOutOfBoundsException
		}
		catch(ArrayIndexOutOfBoundsException aIE) {
			System.out.println("Exception handled");
		}
		finally {
			System.out.println("Main code");
		}
		/*String name=null;
		System.out.println(name.length());  */ //java.lang.NullPointerException

	}

}
