package pl.com.matinf.courses.java.basics.labirynth;

public class Node {

	private int xCoord;
	private int yCoord;
	private boolean visited = false;
	
	/**
	 * 0 - left W 1 - top N 2 - right E 3 - bottom S
	 */
	private Node[] neighbours = new Node[4];
	private boolean connections[] = new boolean[4];

	{
		for (int i = 0; i < connections.length; ++i) {
			this.connections[i] = false;
		}
	}

	public Node(int i, int j, Labirynth labirynth) {
		this.xCoord = i;
		this.yCoord = j;
	}

	public void initNeighbours(Labirynth labirynth) {
		this.neighbours[0] = labirynth.getNode(this.xCoord - 1, this.yCoord);
		this.neighbours[1] = labirynth.getNode(this.xCoord, this.yCoord - 1);
		this.neighbours[2] = labirynth.getNode(this.xCoord + 1, this.yCoord);
		this.neighbours[3] = labirynth.getNode(this.xCoord, this.yCoord + 1);
	}

	public boolean hasUnvisitedNeighbours() {
		for (Node node : this.neighbours) {
			if (node != null && !node.isVisited())
				return true;
		}
		return false;
	}

	public Node getRandomUnvisitedNeighbour() {
		int index = Labirynth.randomGenerator.nextInt(4);
		while (this.neighbours[index] == null || this.neighbours[index].isVisited()) {
			index = Labirynth.randomGenerator.nextInt(4);
		}
		return this.neighbours[index];
	}
	
	private int getIndexNeighbour(Node node) {
		for (int i = 0; i < this.neighbours.length; ++i) {
			if (this.neighbours[i] == node)
				return i;
		}
		return -1;
	}
	
	public Node getNextNeighbourInOrder(int start) {
		for (int index = start; index < this.connections.length; ++index) {
			if (this.connections[index]) {
				return this.neighbours[index];
			}
		}
		return null;
	}

	public int getNeighbourIndex(Node neighbour) {
		for (int index = 0; index < this.neighbours.length; ++index) {
			if (neighbour == this.neighbours[index])
				return index;
		}
		return -1;
	}

	public int getxCoord() {
		return xCoord;
	}

	public void setxCoord(int xCoord) {
		this.xCoord = xCoord;
	}

	public int getyCoord() {
		return yCoord;
	}

	public void setyCoord(int yCoord) {
		this.yCoord = yCoord;
	}

	public boolean isVisited() {
		return visited;
	}

	public void setVisited(boolean visited) {
		this.visited = visited;
	}

	public void addMutualConnection(Node nextNode) {
		this.connections[this.getIndexNeighbour(nextNode)] = true;
		nextNode.addConnection(this);
	}

	private void addConnection(Node neighbour) {
		this.connections[this.getIndexNeighbour(neighbour)] = true;
	}

	public void resetNode() {
		this.setVisited(false);
		for (int i = 0; i < this.connections.length; ++i) {
			this.connections[i] = false;
		}
	}

	public Node getConnection(int index) {
		if (this.connections[index])
			return this.neighbours[index];
		return null;
	}

	public Node getW() {
		return this.getConnection(0);
	}

	public Node getN() {
		return this.getConnection(1);
	}

	public Node getE() {
		return this.getConnection(2);
	}

	public Node getS() {
		return this.getConnection(3);
	}
}
