package strukturydanych.grafy;

public class MainClass {

	public static void main(String[] args) {
		
		Graph g = Graph.getSampleGraph(2, 10);
		g.printGraph();
		g.DFS(0);
		g.BFS(0);
		g.Kruskal();
		g.Dijekstra();
	}

}
