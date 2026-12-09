package scanner;
import java.util.Scanner;
public class Samplescanner {

	public static void main(ExampleString[] args) {
		// TODO Auto-generated method stub
	Scanner s=new Scanner(System.in)	;
	System.out.println("enter base");
    int b=s.nextInt();
    System.out.println("enter height");
    int h=s.nextInt();
    int area=(b*h)/2;
     System.out.println("Area"+area);
	}

}
