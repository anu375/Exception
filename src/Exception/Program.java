package Exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
		System.out.println("enter num1 : ");
		int num1 = sc.nextInt();
		System.out.println("enter num2 : ");
		int num2 = sc.nextInt();
		int result = num1/num2;
		System.out.println("Result : "+result);
		}catch(ArithmeticException | InputMismatchException ai) {
			System.out.println(ai.getMessage());
		}
	}
	public static void main5(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter num1 : ");
		try {
		int num1 = sc.nextInt();
		System.out.println("enter num2 : ");
		int num2 = sc.nextInt();
		int result = num1/num2;
		System.out.println("Result = "+result);
		}catch(ArithmeticException ae) {
			System.out.println(ae.getMessage());
		}catch(InputMismatchException ime) {
			System.out.println(ime.getMessage());
		}
	}
	public static void main4(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
		System.out.println("enter num1 : ");
		int num1 = sc.nextInt();
		System.out.println("enter num2 : ");
		int num2 = sc.nextInt();
		int result = num1/num2;
		System.out.println("Result = "+result);
		}catch(Exception ex) {
			System.out.println(ex.getMessage());
		}
	}
	public static void main3(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter num1 : ");
		int num1 = sc.nextInt();
		System.out.println("enter num2 : ");
		int num2 = sc.nextInt();
		try {
		int result = num1/num2;
		System.out.println("Result = "+result);
		}catch(ArithmeticException ae) {
			System.out.println(ae.getMessage());
		}
	}
	public static void main2(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter num1 : ");
		int num1 =sc.nextInt();
		System.out.println("enter num2 : ");
		int num2 = sc.nextInt();
		int result = num1/num2;
		System.out.println("Result : "+result);
	}
	public static void main1(String[] args) {
		int num1 = 10;
		int num2 = 2;
		int result = num1/num2;
		System.out.println("Result = "+result);
	}
	
}
