package strukturydanych.drzewa;

public class MainClassTree {

	public static void main(String[] args) {

		System.out.println("NODE TREE");
		Node root = Node.getTree(0);
		root.preOrder();
		root.postOrder();
		System.out.println("BST TREE");
		BSTNode rootbst = BSTNode.getRandomTree(10);
		rootbst.printTree();
		rootbst.inorder();
	}

}
