package com.Framework.ArrayList;
import java.util.ArrayList;

public class ArrayListImpl {
	public static void main(String[] args) {
		ArrayList<Integer> num = new ArrayList<>(); // Declared array list to store integer
		ArrayList<String> str = new ArrayList<>(); // Declared array list to store string
		ArrayList<Character> ch = new ArrayList<>(); // Declared array list to store character
		
		//Adding value to ArrayList --> Integer
		num.add(10); // Add function in array list ro add data into an arraylist
		num.add(20);
		num.add(30);
		
		num.add(1,15); // Add function with two parameters helps to insert data in specific index
		num.addFirst(5); //Inserting at beginning of the list
		num.addLast(40); // Inserting at the of the list
		System.out.println(num.contains(15));  // boolean function to check whether the specific data is present or not
		System.out.println(num.get(4)); // get take the index as parameter and return the value
		System.out.println(num.indexOf(30));
		System.out.println(num.lastIndexOf(30));
		
		//Code to display ArrayList
		System.out.println("The size of Integer array list is: " +num.size());
		for(int i : num) {
			System.out.println(i + " ");
		}
		
		//Adding value to ArrayList --> String
		str.add("C");
		str.add("Cpp");
		str.add("Python");
		str.add("Java");
		//Code to display ArrayList
		System.out.println("The size of String array list is: " +str.size());
		for(String i : str) {
			System.out.println(i + " ");
		}
		System.out.println();
		
		// Just for Ex
		ArrayList<Character> demo =  new ArrayList<>();
		demo.add('Y');
		demo.add('Z');
		
		//Adding value to ArrayList --> Character
		ch.add('a');
		ch.add('e');
		ch.add('i');
		ch.add('o');
		ch.add('u');
		ch.addAll(demo); // Merging two list
		ch.addAll(2,demo); //Inserting whole list in a particular Index
		System.out.println(ch.containsAll(demo));
		ch.remove(1); // Removes single data only
		ch.removeAll(demo); // Remove the whole List if present in the current list
		
		
		System.out.println("The size of Character array list is: " +ch.size());
		for(char i : ch) {
			System.out.println(i + " ");
		}
		System.out.println();

		

	}

}
