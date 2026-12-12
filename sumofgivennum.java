package BasicsandLoops;

import java.util.Scanner;

public class sumofgivennum {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int i;
	int sum=0;
	System.out.println("Enter a Number:");
	int num=sc.nextInt();
	for(i=0;i<=num;i++) {
		sum=sum+i;
		
	}
	System.out.println(sum);
}
}
