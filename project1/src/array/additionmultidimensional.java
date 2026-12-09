package array;

public class additionmultidimensional {

	public static void main(String[] args) {
		int sum=0;
		// TODO Auto-generated method stub
		int arr[][]= {{1,2,3},{4,5,6},{7,8,9}};
		for(int i=0;i<3;i++){
			for(int j=0;j<3;j++) {
				sum=sum+arr[i][j];
	}
			System.out.println("SUM="+sum);
}
}
}