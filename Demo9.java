package ExceptionHandling;

public class Demo9 {
	public static void main(String[] args) {
		String value="ABC";
		try {
			int number=Integer.parseInt(value);
			System.out.println(number);
		}
		catch(NumberFormatException e) {
			System.out.println("invalid number formate");
			System.out.println(e.getMessage());
		}
	}

}
