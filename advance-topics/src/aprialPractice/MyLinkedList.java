package aprialPractice;

public class MyLinkedList {

	private Node head;

	private class Node {
		private Integer data;
		private Node next;

		Node(Integer data) {
			this.data = data;
		}

	}

	public void add(Integer data) {

		Node node = new Node(data);

		if (head == null) {
			head = node;
		} else {

			Node temp = head;
			while (temp.next != null) {
				temp = temp.next;
			}

			temp.next = node;
		}

	}

	@Override
	public String toString() {

		String s = "";

		Node temp = head;
		// 1010

		while (temp != null) {

			s = s + temp.data;
			s = s + " ";
			temp = temp.next;

		}

		return s;

	}

}
