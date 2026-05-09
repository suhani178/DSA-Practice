package com.Framework.HashMap;
// Best practice for industry oriented importing
import java.util.Map;
import java.util.HashMap;
public class HashMapImp {
	//HashMap is used for frequency ; for example --> Array - [1,2,2,3,1,4,4,5]
	public static void main(String[] args) {
		//TODO Auto-generated method 
		int count = 0;

		/* Map<Integer, String> details = new HashMap<>(); //Declaration of HashMap with Integer key and S tring type value

		details.put(1,"Kolkata");
		details.put(2, "Durgapur");
		details.put(3, "Delhi");
		System.out.println(details);
		System.out.println(details.get(2)); // Take Key Return Value
		System.out.println(details.isEmpty());
		System.out.println(details.containsValue("Delhi"));
		System.out.println(details.containsKey(1)); */
		
		/* TO FIND THE FREQUENCY OF EACH ELEMENT -->
		 * int arr[] = {1,2,2,3,1,4,4,5};
		Map<Integer , Integer> map = new HashMap<>();
		for(int data : arr) {
			if(map.containsKey(data)) {
				map.put(data, map.getOrDefault(data, 0)+1);	
			}
			else {
				map.put(data,  1);
			}

		}
		System.out.println(map); */
		
		
		
		/* TO FIND FREQUENCY OF A STRING -->
		 * String name = "AABCAAADEEF";
		Map<Character , Integer> map = new HashMap<>();
		for(char c : name.toCharArray()) {
			if(map.containsKey(c)) {
				map.put(c, map.getOrDefault(c, 0)+1);	
			}
			else {
				map.put(c,  1);
			}	
		}
		System.out.println(map); */
		
		
//		TO FIND TO FIND TOTAL FREQUENCY IN A ARRAY
		int arr[] = {1,2,2,3,1,4,4,5,3};
		Map<Integer , Integer> mapi = new HashMap<>();
		for(int x : arr) {
			if(mapi.containsKey(x)) count++;
			else mapi.put(x, 1);
		}
 
		System.out.println(count);

	}


}
