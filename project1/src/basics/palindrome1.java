package basics;

public class palindrome1 {
	public static void main(String[] args) {
		int a=121;
				int temp=a;
		 int reverse = 0;

	        while (a > 0) {
	            int rem = a % 10;
	            reverse = reverse * 10 + rem;
	            a= a / 10;
	        }
	        System.out.println(reverse);
	        if(temp==reverse)
	        {
	        	System.out.println("number is palindrome");
		}
	        else
	        {
	        	System.out.println("number is not palindrome");
	}

	        
	        }
}
	        
