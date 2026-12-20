package arraylistprogrames;

public class MyLinkedList {

	private Node head;
	
	private class Node{
		Node next;
		int data;
		Node(int data){
			this.data = data;
		}
	}
	
	public void add(int data) {
		
		//new node 
		//question where should add this node?
		Node newNode = new Node(data);
		if(head == null) {
			head = newNode;
		} else {
			Node temp = head;
			while(temp.next != null) {
				temp = temp.next;
			}
			temp.next = newNode;
		}
	}
	
	@Override
	public String toString() {

		StringBuilder sb = new StringBuilder();
		Node temp = head;
		while(temp != null) {
			sb.append(" "+temp.data);
			temp = temp.next;
		}
		return sb.toString();
		
		
	}
	
	
}
