package array;

public class MetricsAddition {
public static void main(String[] args) {
	int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
	int arrr[][]= {{1,2,3},{4,5,6},{7,8,9}};
	int summ[][]=new int[3][3];
	for(int i=0;i<3;i++)
	{
		for(int j=0;j<3;j++) {
			summ[i][j]=arr[i][j]+arrr[i][j];
		}	
}

      for(int i=0;i<3;i++){
    	 
	   for(int j=0;j<3;j++) {
		   System.out.print(summ[i][j]+"\t");
	   }
	   System.out.println(""); 
}
}
}