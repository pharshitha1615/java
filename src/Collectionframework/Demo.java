package Collectionframework;

import java.util.ArrayList;
public class Demo {
	public static void main(String[] args) {
		ArrayList<Object> a = new ArrayList<>();
		Stud s1 = new Stud(101, "Alex");
		Stud s2 = new Stud(102, "Ben");
		Stud s3 = new Stud(103, "Chloe");
		Stud s4 = new Stud(104, "Dek");
		
		a.add(s1);
		a.add(s2);
		a.add(s3);
		a.add(s4);
		a.add(new Stud(105, "Krish"));
		a.remove(new Stud(105, "Krish"));
		
		
		
		System.out.println(a);
		
	}

}