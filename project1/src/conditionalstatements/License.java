package conditionalstatements;

import java.util.Scanner;

public class License {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("enter a age");
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		if(a>=18) {
	   System.out.println("eligible");
		}
		else
		{
			System.out.println("not eligible1");	
		}
			
	
	}

}