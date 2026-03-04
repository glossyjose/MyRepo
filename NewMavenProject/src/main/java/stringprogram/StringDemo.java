package stringprogram;

public class StringDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="Hello";
		String s2="Hello";  //String object using String literals
		
		String s3=new String("Glossy"); //String object using new keyword
		
		System.out.println(s1);
		System.out.println(s3);
		
		//charAt()  To return the character of the string based on the index position
		System.out.println(s3.charAt(0));
		
		
		//length()  To return the length of the string
		System.out.println(s3.length());
		
		//concat() To add new string to the existing string
		System.out.println(s1.concat(s3));
		System.out.println(s1.concat(" Java"));
		System.out.println(s1);
		
		
		//contains() to check whether a character or word is present in the string (returns true or false)
		System.out.println(s3.contains("S"));
		System.out.println(s3.contains("y"));
		System.out.println(s3.contains(s1));
		System.out.println(s3.contains("Glos"));
		
		
		//isEmpty() to check whether the string is empty or not (returns true or false)
		System.out.println(s3.isEmpty());
		String s4="";
		System.out.println(s4.isEmpty());
		
		//toUpperCase() to convert small case letters to upper case 
		System.out.println(s3.toUpperCase());
		System.out.println(s1.toUpperCase());
		
		//toLowerCae() to convert Upper case letters to lower case 
		System.out.println(s3);
		System.out.println(s3.toLowerCase());
		System.out.println(s1.toUpperCase().toLowerCase());
		
		//valueOf() => type conversion of any datatype to string
		int var1 = 11;
		System.out.println(String.valueOf(var1));
		
		
		//equals() method to check whether two strings are equal or not
		String s5 = "Java";
		String s6 = "java";
		String s7 = "java";
		String s8 = new String("java");
		String s9 = new String("java");
		
		System.out.println("hey" +s6.equals(s7)); //true
		System.out.println(s5.equals(s6));	 //false
		System.out.println(s8.equals(s9)); //true
		System.out.println(s8.equals(s5)); //false
		
		//equalsIgnoreCase =>ignore the case and check if the given string is equal or not
		System.out.println(s5.equalsIgnoreCase(s6));
		
		//== equals operator
		System.out.println(s6==s7); //literal string is pointing to same location, hence it is true
		System.out.println(s6==s5);  
		 
		System.out.println(s8==s9);  //new keyword object is pointing to 2 different location, hence it is false
		//equal operator is used to compare the object references. if 2 variables pointing to the same memory location. On the other hand equals method is used to check the value
	    
		
		// trim() used to remove the leading and trailing spaces
		String var3 = " I am from Trivandrum ";
		System.out.println(var3.trim());
		
		
		//subString() to extract the part of the string
		System.out.println(var3.substring(10));
		System.out.println(s5.substring(0));
		System.out.println(var3.substring(6, 15));
		System.out.println(s7==s8);
		
		System.out.println("testing: " +var3);
		
		String var4 = "Amma";
		String var5 = "Amma";
		String var6 = new String("Appa");
		String var7 =new String("Appa");
		System.out.println(var4==var5);
		System.out.println(var6==var7);
	 }
	

}
