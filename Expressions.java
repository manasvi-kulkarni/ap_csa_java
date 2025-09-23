public class Expressions
{
	public static void main(String[] args)
	{
		System.out.print("Addition: 4 + 5 = ");
		System.out.println(4 + 5);
		System.out.print("Subtraction: 4 - 5 = ");
		System.out.println(4 - 5);
		System.out.print("Multiplication: 4 * 5 = ");
		System.out.println(4 * 5);
		System.out.print("Division: 4 / 5 = ");
		System.out.println(4 / 5);
		System.out.print("Remainder: 4 % 5 = ");
		System.out.println(4 % 5);

		System.out.print("\nTwo int values evaluates to an int value: 4 + 5 = ");
		System.out.println(4 + 5);
		System.out.print("Two double values evaluates to a double value: 4.5 + 5.6 = ");
		System.out.println(4.5 + 5.6);
		System.out.print("An arithmetic operation that uses at least one double value will evaluate to a double value: 4 + 5.6 = ");
		System.out.println(4 + 5.6);

		//add additional code statements below	
		System.out.println("\nAdding variables to the expressions: ");
		int x = 4;
		int y = 5;
		
		System.out.println(x+y);
		System.out.println(x-y);

		double a = 2.3;
		double b = 4.5;
		System.out.println(a+b);

		System.out.println("\nAnother example with one int value and one double value: ");
		int c = 2;  
		double d = 4.5;  
		System.out.println(c + d);

		System.out.print("\nInteger division example: 4 / 5 = ");
		int e = 4;
		int f = 5;
		System.out.println(e/f);

		System.out.print("\nReal number division example: 4 / 5 = ");
		double g = 4;  
		int h = 5;  
		System.out.println(g/h);

		System.out.print("\nRemainder division example: 12 % 7 = ");
		System.out.println(12 % 7);
		System.out.print("\nRemainder division example: 24 % 9 = ");
		System.out.println(24 % 9);

		int num = 37;
		if (num % 2 == 0)
			System.out.println("num is even");
		else
			System.out.println("num is odd");

		System.out.print("\nAttempting to divide by 0: 5 / 0 = ");
		int j = 5;  
		System.out.println(j/0);
	}
}