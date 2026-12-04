package strukturydanych.grafy;


public class GraphEdge {
	int weight;
	GraphNode target;
	GraphNode source;
	
	public GraphEdge(GraphNode source, GraphNode target, int weight) {
		this.weight = weight;
		this.target = target;
		this.source = source;
	}
	
}
