package aprialPractice;

public class Linkedlists {
	private Node head;
	private class Node{
		
		private Integer data;
		private Node next;
		
		Node(Integer data){
			this.data=data;
		}
		
	}
	
	public void add (Integer data) {
		Node node = new Node(data);
		if (head == null) {
			head=node;
		}else {
			Node temp = head;
			if(temp.next!=null) {
				temp= temp.next;
			}
			temp.next=node;
		}
		
	}
}


