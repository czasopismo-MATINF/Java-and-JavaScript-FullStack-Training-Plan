package pl.com.matinf.courses.java.basics.labirynth;

import java.util.List;
import java.util.Random;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

public class Labirynth {

	static private char CC = '+';
	static private char VWC = '|';
	static private char HWC = '-';
	static private char WC = '*';
	static private char SC = ' ';
	static private char SSC = '.';

	public static Random randomGenerator = new Random();

	private int xSize;
	private int ySize;

	private Node grid[][];

	public Labirynth(int xSize, int ySize) {
		this.xSize = xSize;
		this.ySize = ySize;
		init();
	}

	public void init() {
		grid = new Node[this.xSize][this.ySize];
		for (int i = 0; i < this.xSize; ++i) {
			for (int j = 0; j < this.ySize; ++j) {
				grid[i][j] = new Node(i, j, this);
			}
		}
		for (int i = 0; i < this.xSize; ++i) {
			for (int j = 0; j < this.ySize; ++j) {
				grid[i][j].initNeighbours(this);
			}
		}
	}

	public int getxSize() {
		return xSize;
	}

	public void setxSize(int xSize) {
		this.xSize = xSize;
	}

	public int getySize() {
		return ySize;
	}

	public void setySize(int ySize) {
		this.ySize = ySize;
	}

	public Node getNode(int i, int j) {
		if (i < 0 || i >= this.xSize)
			return null;
		if (j < 0 || j >= this.ySize)
			return null;
		return this.grid[i][j];
	}

	private void initGenerator() {
		for (int i = 0; i < this.xSize; ++i) {
			for (int j = 0; j < this.ySize; ++j) {
				this.grid[i][j].resetNode();
			}
		}
	}

	public void runGenerator(int startX, int startY) {
		initGenerator();
		List<Node> stack = new LinkedList<>();
		stack.add(0, this.getNode(startX, startY));
		while (!stack.isEmpty()) {
			Node top = stack.get(0);
			/**
			 * jesli wezel ma nieodwiedzonych sasiadow, to wez jednego, polacz
			 * ich korytarzem i odloz go na stos w przeciwnym wypadku zdejmij
			 * ten wezel ze stosu
			 */
			if (top.hasUnvisitedNeighbours()) {
				Node nextNode = top.getRandomUnvisitedNeighbour();
				stack.add(0, nextNode);
				/**
				 * dodanie korytarza pomiedzy nextNode a Node i odznaczenie
				 * wezla jako odwiedzonego
				 */
				nextNode.setVisited(true);
				top.addMutualConnection(nextNode);
			} else {
				stack.remove(0);
			}
		}
	}

	private Node getFinalNode() {
		return this.getNode(this.xSize - 1, this.ySize - 1);
	}

	public List<Node> findSolution(int startX, int startY) {

		List<Node> solutionStack = new LinkedList<Node>();
		List<Integer> nextNeighbourStack = new LinkedList<Integer>();
		List<Node> shortestSolution = null;

		solutionStack.add(0, this.getNode(startX, startY));
		nextNeighbourStack.add(0, 0);

		while (!solutionStack.isEmpty()) {
			Node top = solutionStack.get(0);
			int topNext = nextNeighbourStack.get(0);
			if(top == getFinalNode()) {
				if(shortestSolution == null || shortestSolution.size() > solutionStack.size()) {
					shortestSolution = new LinkedList<Node>(solutionStack);
				}
			}
			Node nextToBeVisitedNeighbour = top.getNextNeighbourInOrder(topNext);
			while (nextToBeVisitedNeighbour != null && solutionStack.contains(nextToBeVisitedNeighbour)) {
				nextToBeVisitedNeighbour = top
						.getNextNeighbourInOrder(top.getNeighbourIndex(nextToBeVisitedNeighbour) + 1);
			}
			if (nextToBeVisitedNeighbour != null) {
				nextNeighbourStack.remove(0);
				nextNeighbourStack.add(0, top.getNeighbourIndex(nextToBeVisitedNeighbour) + 1);
				solutionStack.add(0, nextToBeVisitedNeighbour);
				nextNeighbourStack.add(0, 0);
			} else {
				solutionStack.remove(0);
				nextNeighbourStack.remove(0);
			}
		}

		if(shortestSolution != null) Collections.reverse(shortestSolution);
		return shortestSolution;
	}

	public void printLabirynth(List<Node> solution) {
		PrintStream p = System.out;
		for (int j = 0; j < this.ySize; ++j) {
			for (int i = 0; i < this.xSize; ++i) {
				Node n = this.getNode(i, j);
				p.print(CC);
				if (n.getN() != null) {
					p.print(SC);
				} else {
					p.print(HWC);
				}
			}
			p.println(CC);
			for (int i = 0; i < this.xSize; ++i) {
				Node n = this.getNode(i, j);
				if (n.getW() != null) {
					p.print(SC);
				} else {
					p.print(VWC);
				}
				if (solution != null && solution.contains(n)) {
					p.print(SSC);
				} else {
					p.print(SC);
				}
			}
			p.println(VWC);
		}
		for (int i = 0; i < xSize; ++i) {
			p.print(CC);
			p.print(HWC);
		}
		p.print(CC);
	}

	public List<String> getLabirynthAsStringList() {
		List<String> lAS = new ArrayList<>();
		StringBuilder builder = new StringBuilder();
		for (int j = 0; j < this.ySize; ++j) {
			builder = new StringBuilder();
			for (int i = 0; i < this.xSize; ++i) {
				Node n = this.getNode(i, j);
				builder.append(WC);
				if (n.getN() != null) {
					builder.append(SC);
				} else {
					builder.append(WC);
				}
			}
			builder.append(WC);
			lAS.add(builder.toString());
			builder = new StringBuilder();
			for (int i = 0; i < this.xSize; ++i) {
				Node n = this.getNode(i, j);
				if (n.getW() != null) {
					builder.append(SC);
				} else {
					builder.append(WC);
				}
				builder.append(SC);
			}
			builder.append(WC);
			lAS.add(builder.toString());
		}
		builder = new StringBuilder();
		for (int i = 0; i < xSize; ++i) {
			builder.append(WC);
			builder.append(WC);
		}
		builder.append(WC);
		lAS.add(builder.toString());
		return lAS;
	}

}
