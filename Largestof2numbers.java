package BasicsandLoops;

import java.util.Scanner;

public class Largestof2numbers {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number1:");
	int num1=sc.nextInt();
	System.out.println("Enter a number2:");
	int num2=sc.nextInt();
	if(num1>num2) {
		System.out.println("Num1 is greater than num2:");
	}else if(num2>num1){
		System.out.println("Num2 is greater than num1");
	}else {
		System.out.println("Both numbers are Equal");
	}
}
}
