package com.Framework.Queue;

public class QueueArray {
	int[] queue;
	int front;
	int rear;
	int size;
	int count;
	QueueArray(int size){
		this.size = size;
		queue = new int[size];
		front = 0;
		rear = -1;
		count = 0;
		
	}
	void EnQueue(int Value) {
		if(rear == size - 1) {
			System.out.println("Queue is full");
			return;
		}
		queue[++rear] = Value;
		System.out.println(Value+ "Enqueued");
		++count;
		
	}
	void Remove() {
		if(rear == -1 || count == 0) {
			System.out.println("Queue is empty");
			return;	
		}

		System.out.println(queue[front]+ "removed");
		++front;
		--count;
	}
	
	void Display() {
		if(rear == 1 || count == 0) {
			System.out.println("Qu"
					+ "eue is empty");
			return;	

		
		}
		for(int i = front; i <= rear; ++i) {
			System.out.print(queue[i] + " ");
	}
		System.out.println();

	}

}
