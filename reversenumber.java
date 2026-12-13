package BasicsandLoops;

import java.util.Scanner;

public class reversenumber {
public static void main(String[] args) {
	int reverse=0;
	int digit=0;
	 Scanner sc = new Scanner(System.in);

     System.out.println("Enter a number:");
     int num = sc.nextInt();
	while(num!=0) {
		digit=num%10;
		num=num/10;
		reverse=reverse*10+digit;
		
	}
	System.out.println(reverse);
}
}
