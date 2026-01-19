
package LinkList;

import java.util.ArrayList;

public class Int3_Array {
	public static void main(String[] args) {
		
		ArrayList <Integer> list = new ArrayList<>();
		int sum = 0;
		
		for(int i = 1; i<= 10 + 1; i++) {
			list.add(i);
		}
		for(int i = 0; i<list.size();i++) {
			sum +=i;
		}
		System.out.println(sum);

	}

}
