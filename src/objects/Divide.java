package objects;
import java.util.Scanner;


public class Divide {
	public static void main(String[] args) {
		divide();
		
	}
	public static void divide() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Divide method Started");
		
		System.out.println("Enter first Number");
		 double num1 = sc.nextDouble();
		 System.out.println("Enter secound Number");
		 double num2 = sc.nextDouble();
		 try {
		System.out.println("Result is :"+(num1/num2));
		 }
		 catch(ArithmeticException e) {
			 System.out.println("dferjfi");
		 }
		System.out.println("Division method Ended");
		
		
	}
	

}
