package strukturydanych.grafy.simple;

public class MainClassSimple {

	public static void main(String[] args) {
		
		GraphSimple g = GraphSimple.getSampleGraph(2, 10);
		g.printGraph();
		g.Hamilton();
		g.PrimsAlgorithm(g.nodes.values().iterator().next());
	}

}
