package com.Framework.Queue;

public class QueueImpI {
	public static void main(String[] args) {
		
		QueueArray Q = new QueueArray(4);
		Q.EnQueue(10);
		Q.EnQueue(20);
		Q.EnQueue(30);
		Q.EnQueue(40);
		Q.Display();
		Q.Remove();
		Q.Display();

		



	}

}
