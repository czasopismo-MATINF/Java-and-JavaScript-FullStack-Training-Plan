package strukturydanych.drzewa;

import java.util.Random;

public class BSTNode {
	BSTNode left = null;
	BSTNode right = null;
	int value;
	
	public BSTNode(int value, BSTNode l, BSTNode r) {
		this.left = l;
		this.right = r;
		this.value = value;
	}
	
	private static boolean insertValueRecur(BSTNode node, int value) {
		if(node.value == value) return false;
		if(node.value > value) {
			if(node.left == null) {
				node.left = new BSTNode(value, null, null);
				return true;
			} else {
				return node.left.insertValue(value);
			}
		} else {
			if(node.right == null) {
				node.right = new BSTNode(value, null, null);
				return true;
			} else {
				return node.right.insertValue(value);
			}	
		}
	}
	
	public boolean insertValue(int value) {
		return BSTNode.insertValueRecur(this, value);
	}
	
	static public BSTNode getRandomTree(int size) {
		Random r = new Random();
		BSTNode root = new BSTNode(r.nextInt(20), null, null);
		for(int i = 1; i < size; ++i) {
			root.insertValue(r.nextInt(20));
		}
		return root;
	}
	
	private static void printTreeRecur(BSTNode node) {
		H.p("" + node.value + " L" + ((node.left==null)?"-":(node.left.value)) + " R" + ((node.right==null)?"-":(node.right.value)));
		H.pn();
		if(node.left != null) {
			BSTNode.printTreeRecur(node.left);
		}
		if(node.right != null) {
			BSTNode.printTreeRecur(node.right);
		}
	}
	
	public void printTree() {
		BSTNode.printTreeRecur(this);
	}
	
	static private void inorder(BSTNode node) {
		if(node.left != null) {
			BSTNode.inorder(node.left);
		}
		H.p(" " + node.value);
		if(node.right != null) {
			BSTNode.inorder(node.right);
		}
	}
	
	public void inorder() {
		H.p("INORDER: ");
		BSTNode.inorder(this);
		H.pn();
	}
	
}
