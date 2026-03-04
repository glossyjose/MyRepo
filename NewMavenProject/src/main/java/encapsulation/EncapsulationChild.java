package encapsulation;

public class EncapsulationChild {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		EncapsulationParent obj = new EncapsulationParent();
		obj.setName("Ram");
		System.out.println(obj.getName());
		obj.setAge(55);
		System.out.println(obj.getAge());
	}

}
