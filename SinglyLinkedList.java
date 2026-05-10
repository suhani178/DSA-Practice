package com.java.TrainingSession.LinkedList;

public class SinglyLinkedList {
	 
	private Node Head; //This is the Head node Pointer which will point to the First Node.
	
	//Function To Insert New Node at the Beginning of LinkedList
	public void InsertAtBeginning(int Data) {
		Node NewNode = new Node(Data); //Allocate memory to new node
		
		NewNode.next = Head; // Assign the address of Head in the next of new node
		Head = NewNode; // Point the head pointer to the new node
	}
		//Function to insert New node at the end of the Linked List
		public void InsertAtEnd(int Data) {
			Node NewNode = new Node(Data);
			if(Head==null) {
				Head = NewNode;
				return;
			}
			//If the Linked List is not empty
			Node DummyNode = Head;
			while(DummyNode.next != null) {
				DummyNode = DummyNode.next;
			}
			//Once node reach to an end
			DummyNode.next = NewNode;		
		
	}
    
	public void DisplayList() {
		if(Head==null) {  // Check whether the Head is null or not
			System.out.println("Linked List Empty");  //If null, the linked ist is empty
			return;                      //Exit Function
		}
		//If Linked List is not empty
		Node DummyNode = Head;      //Take a DummyNode pointer for iteration
		while(DummyNode != null) {  // Iterate until you found no data
			System.out.print(DummyNode.data +" --> "); // Print the value first
			DummyNode = DummyNode.next;
		}
		System.out.println("NULL");
	} 
	//Function to Search Any value in Linked List
	public boolean Search(int Data) {
		Node DummyNode = Head;
		while(DummyNode != null) {
			if (DummyNode.data == Data) {
				return true;
			}
			DummyNode = DummyNode.next;
	
		}
		return false;
	}
	
	//Function to insert node at any position
	public void InsertAtPosition(int Data, int Position) {
		if(Head == null) {
			System.out.println("Linked list Empty");
			return;
		}
		if(Position < 1) {
			System.out.println("Position must be greater than or equal to 1");
			return;
		}
		
		Node NewNode = new Node(Data);
		Node DummyNode = Head;
		if(Position == 1) {
			NewNode.next = Head;
			Head = NewNode;
			return;
		}
		for(int i = 1; i < Position - 1 && DummyNode != null ; ++i) {
			DummyNode = DummyNode.next; 
		}
		if(DummyNode == null) {
			System.out.println("Position Out of range");
			return;

		}
		NewNode.next = DummyNode.next;
		DummyNode.next = NewNode;
	}
		
		// Function to delete node at any position
		public void DeleteAtPosition(int Position) {
			if(Head == null) {
				System.out.println("Linked list is empty");
			}
			if(Position == 1) {
				Head = Head.next;
				return;
			}
			Node DummyNode = Head;
			for(int i = 1; i < Position - 1 && DummyNode != null ; ++i) {
				DummyNode = DummyNode.next; 
			}
			if(DummyNode == null) {
				System.out.println("Position Out of range");
				return;

			}
			DummyNode.next = DummyNode.next.next;	
	}
		//function to delete node by value
		public void DeleteByValue(int Data) {
			if(Head == null) {
				System.out.println("Linked list is empty");
				return;
			}
			if(Head.data == Data)	{
				Head = Head.next;
				return;
			}
			Node DummyNode = Head;
			while(DummyNode.next != null && DummyNode.next.data!= Data) {
				DummyNode = DummyNode.next;
				
			}
			if(DummyNode == null || DummyNode.next == null) {
				System.out.println("Value not found");
				return;
			}
			DummyNode.next = DummyNode.next.next;
		
		
		}
}






          