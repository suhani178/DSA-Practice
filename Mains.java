package com.java.TrainingSession.LinkedList;

public class Mains {
	public static void main(String[] args) {
	SinglyLinkedList List = new SinglyLinkedList();
	List.InsertAtEnd(20);
	List.InsertAtEnd(30);
	List.InsertAtBeginning(10);
	List.InsertAtPosition(100,2);
	List.DeleteAtPosition(3);
	List.DeleteByValue(20);
	List.DisplayList();
	System.out.println(List.Search(100));
	}
} 
