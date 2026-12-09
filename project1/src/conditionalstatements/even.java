package conditionalstatements;

import java.util.Scanner;

public class even {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter a number");
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		if(a%2==0) {
	   System.out.println("even");
		}
		else
		{
			System.out.println("odd");	
		}
			
	
	}

}
