package collectionExample;

import java.util.ArrayList;
import java.util.Iterator;

public class CollectionArrayListExample {

	public static void main(String[] args) {
		ArrayList<String> arr1 = new ArrayList<String>();
		
		arr1.add("car");
		arr1.add("bike");
		arr1.add("bus");
		arr1.add("auto");
		arr1.add("jeep");
		
		System.out.println(arr1);
		
		ArrayList<String> arr2 = new ArrayList<String>();
		
		arr2.add("chrome");
		arr2.add("firefox");
		arr2.add("edge");
		arr2.add("mozilla");
	
		
		System.out.println(arr2);
		
		//addAll() : to combine two lists 
		System.out.println(arr1.addAll(arr2));
		System.out.println(arr1);
		
		//containAll : check for a list is present in another list
		
		System.out.println(arr1.containsAll(arr2));
		System.out.println(arr2.containsAll(arr1));
		
		//clear() - clear the list
		arr1.clear();
		System.out.println(arr1);
		
		Iterator<String> itr1 = arr2.iterator();
		
		while(itr1.hasNext())
		{
			System.out.println(itr1.next());
		}
		itr1.remove();
		System.out.println(arr2);

	}

}
