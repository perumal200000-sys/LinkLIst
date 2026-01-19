package LinkList;

import java.util.ArrayList;

public class Int2_Array {

	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
		
		for(int  i =1; i<= 10; i++) {
			list.add(i);
		}
		System.out.println("Forloop");
		for(int i = 0; i<list.size(); i++) {
			System.out.println(list.get(i));
		}
		
		System.out.println("Enhanced forloop");
		for( int num : list) {
			System.out.println(num);
		}

	}

}
