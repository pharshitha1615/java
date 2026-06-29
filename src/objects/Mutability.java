package objects;

public class Mutability {
	public static void main(String[] args) {
		//String s = new String("Ravi");
		//s = s+"Kumar";
		//System.out.println(s);
		StringBuilder sb = new StringBuilder("Ravi");
		sb.append("kumar");
		System.out.println(sb);
	}

}
