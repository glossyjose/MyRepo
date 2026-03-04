package collectionExample;

import java.util.HashSet;
import java.util.Set;

public class CollectionSetDemo {

	public static void main(String[] args) {
		
		Set<String> set1 = new HashSet<String>();
		
		//add()
		set1.add("car");
		set1.add("bus");
		set1.add(null);
		set1.add("bus");
		set1.add("car");
		set1.add("auto");
		set1.add("jeep");
		set1.add(null);
		
		System.out.println(set1); //In set, duplicate elements will not be printed
		System.out.println(set1.remove("car"));
		System.out.println(set1);
		
		//addAll(), containAll(), size(), isEmpty(), 

	}

}
