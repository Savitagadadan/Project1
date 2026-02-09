package Oopsconcepts;

import java.util.HashSet;
import java.util.Set;

public class Hashset {

	public static void main(String[] args) {
		
		Set<String> S=new HashSet<>();
		S.add("Savita");
		S.add("Rahul");
		S.add("Shruti");
		S.add("Pavitra");
		S.add("Rakesh");
		S.add("Savita");
		S.add("Savita");
		System.out.println(S);
		//S.remove("Savita");
		//System.out.println(S);
		//to remove all thge elements from the set
		//S.clear();
		//System.out.println(S);
		//to check element is avaiulable in the set or not
		System.out.println(S.isEmpty());
		//find out the length of the set
		System.out.println(S.size());
		// to check element is available in set or not
		System.out.println(S.contains("Savita"));		
	}

}
