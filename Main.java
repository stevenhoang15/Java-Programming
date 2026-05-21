import java.util.Scanner;

public class Main
{
	public static void main(String[] args) {
		System.out.println("Hello World");
		int a = 5;
		int b = 9;
		int tong = a + b;
		
		System.out.println("Tong = " + tong);
				
		Scanner input = new Scanner(System.in);
		System.out.println("Moi ban nhap ten:");
		String name = input.nextLine();
		System.out.println("Ten = " + name);		
	}
}