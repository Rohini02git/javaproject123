package stringmethods;

public class methods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String w="good evening";	
    String t="evening";
    String s="Good";
    String q="good";
    System.out.println(s.length());
    System.out.println(s.concat(q));
    System.out.println(s.equals(q));
    System.out.println(s.equalsIgnoreCase(q));
    System.out.println(w.contains(q));
    System.out.println(q.toUpperCase());
    System.out.println(q.toLowerCase());
    System.out.println(s.startsWith("g"));
    System.out.println(s.endsWith("g"));
    System.out.println(s.endsWith("d"));
    System.out.println(s.trim());
    System.out.println(s.isEmpty());
    System.out.println(s.charAt(3));
    System.out.println(s.replace('G','f'));
    System.out.println(s.replace('o','e'));
	}

}
