package stringprogram;

public class BufferBuilderDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer var1 = new StringBuffer("My name is Glossy");
		StringBuilder var2 = new StringBuilder("I am from Trivandrum");
		System.out.println(var1);
		System.out.println(var2);
		
		//insert() - To insert a word or character to the present string in the index position
		System.out.println(var1.insert(7, "[]"));
		System.out.println(var1);  //var1 is chaged to a new value
		
		
		//append() - To add a new string at the end of the current string
		System.out.println(var1.append(" Jose"));
		System.out.println(var1.append(" " +var2));
		
		//replace() - to replace the character or word in the string
		System.out.println(var2.replace(5, 7, "basically"));
		
		//delete() to delete the starting or ending index position
		System.out.println(var2.delete(5, 13));
		
		//reverse()  to reverse a string
		System.out.println(var2.reverse());
		
		
	}

}
