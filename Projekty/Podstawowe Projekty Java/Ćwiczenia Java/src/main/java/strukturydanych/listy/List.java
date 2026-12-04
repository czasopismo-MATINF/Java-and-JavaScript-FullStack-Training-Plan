package strukturydanych.listy;

import java.util.Random;

public class List {
	
	Node first = null;
	
	public List() {
		
	}
	
	public void add(int el) {
		if(this.first == null) {
			this.first = new Node(el);
		} else {
			Node elem = this.first;
			while(elem.next != null) elem = elem.next;
			elem.next = new Node(el);
		}
	}
	
	public void addFirst(int el) {
		Node elem = first;
		this.first = new Node(el);
		this.first.next = elem;
	}
	
	public boolean searchElement(int el) {
		Node elem = this.first;
		if(elem == null) return false;
		while(elem != null && elem.value != el) elem = elem.next;
		if(elem != null) return true;
		return false;
	}
	
	public void addSort(int el) {
		if(first == null) {
			first = new Node(el);
			return;
		}
		if(first.value > el) {
			Node n = new Node(el);
			n.next = first;
			first = n;
			return;
		}
		Node elem = first;
		while(elem.next != null && elem.next.value < el) {
			elem = elem.next;
		}
		Node n = new Node(el);
		n.next = elem.next;
		elem.next = n;
	}
	
	public void print() {
		Node elem = first;
		while(elem != null) {
			System.out.print(elem.value);
			System.out.print(" ");
			elem = elem.next;
		}
		System.out.println();
	}
	
	public static void main(String args[]) {
		List a = new List();
		a.add(1);
		a.add(7);
		a.add(4);
		a.print();
		List b = new List();
		Random r = new Random();
		for(int i = 0; i < 10; ++i) {
			b.addSort(r.nextInt(100));
		}
		b.print();
	}
	
}
