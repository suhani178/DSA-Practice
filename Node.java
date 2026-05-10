package com.java.TrainingSession.LinkedList;
//Creating A Single Node
public class Node {
  int data; //To Store the value
  Node next; //To store the address of next node
  
  Node(int data){
	  this.data = data;
	  this.next = null; //Next Should be Null after Every Append of new node
  }
}
