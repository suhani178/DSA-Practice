package com.Framework.Stack;

public class StackArray {
	
	int[] stack;  // Declared Array
	int top;      // Declared Top Pointer which points to the Last Inserted Data
	int size;     //Declared size
	
	StackArray(int size){
		this.size = size;
		stack = new int[size];   // Allocated size after Every Object
		top = -1;                // Top Pointer initialized to -1	
	}
	
	//Function to insert an element
	void Push(int Value) {
		if(top == size - 1) {
			System.out.println("Stack Overflow");
			return;                        // Exit Function
		}
		stack[++top] = Value;         // Increment top pointer ; point to index and push the value
	}
	
	//Function to know whether the stack is empty or not and then removing top element
	void Pop() {
		if (top == -1) {
			System.out.println("Stack Underflow");
			return ;
		}
		int remove = stack[top];
		System.out.println(remove + "is popped out ");
		--top;
	}
	
	//Function to get the top element
		int GetPeek() {
			if(top == -1) {
				System.out.println("Stack is empty!");
				return -1;
			}
			int Peek =  stack[top];
			System.out.println(Peek + ": Element ");
			return Peek;

		}
		
		//Function to know whether the stack is empty or not
		boolean isEmpty() {
			return top == -1;
		}
		
		//Function to check if the stack is full or not
		boolean isFull() {
			return top == size - 1;
		}
  

	void display() {
		if(top == -1) {
			System.out.println("Stack Underflow");
			return;

		}
		for(int i = top; i>=0 ; --i) {
			System.out.println(stack[i] + " ");

		}
		System.out.println();
		
	}

}
