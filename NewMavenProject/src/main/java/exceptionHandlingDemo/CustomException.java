package exceptionHandlingDemo;

public class CustomException {

	public static void main(String[] args) throws VotingException {
		int age=2;
		if (age>18)
		{
			System.out.println("Eligible for vote");
		}
		else
		{
			throw new VotingException("Not eligible for vote");
		}

	}

	
}
