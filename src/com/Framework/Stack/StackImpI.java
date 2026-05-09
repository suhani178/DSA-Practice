package com.Framework.Stack;

public class StackImpI {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StackArray stack = new StackArray(4);
		stack.Push(4);
		stack.Push(15);
		stack.Push(56);
		stack.Push(45);
		stack.Pop();
		stack.display();
		stack.GetPeek();
		
	}

}