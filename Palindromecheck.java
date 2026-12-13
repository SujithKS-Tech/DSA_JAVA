package BasicsandLoops;

import java.util.Scanner;

public class Palindromecheck {
public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);

     System.out.println("Enter a number:");
     int num = sc.nextInt();
	int original=num;
	int reverse=0;
	int digit=0;
	while(num!=0) {
		digit=num%10;
		num=num/10;
		reverse=reverse*10+digit;

	}
	if(reverse==original) {
		System.out.println("palindrome number");
	}else {
		System.out.println("Not palindrome number");
	}
	
}
}
