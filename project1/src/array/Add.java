package array;

public class Add {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		int a[]= {3,11,8,10};
		int b[]= {1,5,7,13};
		 int sum[] = new int[4];

        for (int i = 0; i < 4; i++) {
        	
            sum[i] = a[i] + b[i];
            System.out.println(sum[i]);
        }

        
	}

}

