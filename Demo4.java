package ExceptionHandling;

public class Demo4 {
	public static void main(String[] args) {
		int age=15;
		if(age<18) {
			throw new ArithmeticException(
				"Not eligible for vote"
			);
		}
		System.out.println("eligible for vote");
	}

}
