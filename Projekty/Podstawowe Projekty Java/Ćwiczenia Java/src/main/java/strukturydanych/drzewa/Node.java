package strukturydanych.drzewa;
import java.util.LinkedList;
import java.util.List;

public class Node {
	
	List<Node> children = new LinkedList<Node>();
	int id;
	char label;
	
	public Node(int id, char label) {
		this.id = id;
		this.label = label;
	}
	
	public void addChild(Node n) {
		this.children.add(n);
	}

	private void preOrderRecur(Node node) {
		H.p("N" + node.id + " " + node.label + " ");
		for(Node n : node.children) {
			preOrderRecur(n);
		}
	}
	
	public void preOrder() {
		this.preOrderRecur(this);
		H.pn();
	}
	
	private void postOrderRecur(Node node) {
		for(Node n : node.children) {
			postOrderRecur(n);
		}
		H.p("N" + node.id + " " + node.label + " ");
	}
	
	public void postOrder() {
		this.postOrderRecur(this);
		H.pn();
	}
	
	static public Node getTree(int mode) {
		Node n = new Node(0, '+');
		switch(mode) {
			default : {
				Node n1 = new Node(1, 'a');
				Node n2 = new Node(2, 'b');
				Node n3 = new Node(3, 'c');
				n3.addChild(n1);
				n3.addChild(n2);
				n.addChild(n3);
				Node n4 = new Node(4, 'd');
				Node n5 = new Node(5, 'e');
				Node n6 = new Node(6, 'f');
				n6.addChild(n4);
				n6.addChild(n5);
				n.addChild(n6);			
			} break;
		}
		return n;
	}
	
}
