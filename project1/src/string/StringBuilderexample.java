package string;

public class StringBuilderexample {
	public static void main(String[] args) {
		 
		// TODO Auto-generated method stub
		StringBuilder s =new StringBuilder("good");
		 System.out.println(s.append("morning"));
		 System.out.println(s.insert(0,"hello"));
		 System.out.println(s.delete(5,8));
		 //System.out.println(s.reverse());
		 System.out.println(s.deleteCharAt(1));
		 System.out.println(s.replace(5, 8, "000"));
		 System.out.println(s.length());
		 System.out.println(s.charAt(0));
		 System.out.println(s);
	}

}


