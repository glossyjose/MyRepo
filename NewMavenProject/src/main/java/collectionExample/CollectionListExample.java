package collectionExample;

import java.util.ArrayList;
import java.util.List;

public class CollectionListExample {

	public static void main(String[] args) {
		List <String> li = new ArrayList();
		System.out.println(li);
		
		//add() method : to add the elements in the collection
		
		li.add("blue");
		li.add("green");
		li.add("yellow");
		li.add(null);
		li.add("green");
		li.add(null);
		
		System.out.println(li);
		
		//indexOf : to return the index of the particular element in the collection
		
		System.out.println(li.indexOf("green"));
		
		//lastIndexOf() : to return the last index of the element when it has repeated elements
		
		System.out.println(li.lastIndexOf("green"));
		
		//remove() : to remove the elements based on index position or based on the object
		
		System.out.println(li.remove(2)); //based on index position
		System.out.println(li.remove("green")); //based on object
		System.out.println(li);
		
		
		//get() : to get the object in the list
		System.out.println(li.get(1)); //to retrieve the element
		System.out.println(li.getFirst());
		
		//contains() : to check whether the element is contained or not
		
		System.out.println(li.contains("green"));
		System.out.println(li.contains("yellow"));
		
		//isEmpty() : to check whether the list is empty or not
		
		System.out.println(li.isEmpty());
		
		//size() : to find the length/size of the list
		
		System.out.println(li.size());
		
		for (int i=0; i<li.size(); i++)
		{
			System.out.println(li.get(i));
		}
		
		for (String var:li)
		{
			System.err.println(var);
		}
		

	}

}
