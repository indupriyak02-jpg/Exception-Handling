package ExceptionHandling;

public class Demo7 {
	public static void main(String[] args) {
		try {
			System.out.println("Outer try");
			try {
				int a=10/0;
			}
			catch(ArithmeticException e) {
				System.out.println("Inner try");
			}
			int arr[]= {10,20};
			System.out.println(arr[5]);
		}
		catch(ArrayIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
	}

}
