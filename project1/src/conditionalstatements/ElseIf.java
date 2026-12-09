package conditionalstatements;

import java.util.Scanner;

public class ElseIf {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int a=sc.nextInt();
		if(a>0) {
	   System.out.println("positive");
		}
		else if(a<0) 
		{
			System.out.println("negative");	
		}
		else
		{
			System.out.println("zero");	
		}

	}

}
