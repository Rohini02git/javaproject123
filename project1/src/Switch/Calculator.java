package Switch;
import java.util.*;

public class Calculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a n1:");
        int n1 = sc.nextInt();

        System.out.println("Enter the operator:");
        char op = sc.next().charAt(0);

        System.out.println("Enter a n2:");
        int n2 = sc.nextInt();

        switch(op) {

            case '+':
                System.out.println("Sum=" + (n1+n2));
                break;

            case '-':
                System.out.println("Difference=" + (n1-n2));
                break;

            case '*':
                System.out.println("Product=" + (n1*n2));
                break;

            case '/':
                System.out.println("Division=" + (n1/n2));
                break;

            default:
                System.out.println("Invalid operator");
        }
    }
}
