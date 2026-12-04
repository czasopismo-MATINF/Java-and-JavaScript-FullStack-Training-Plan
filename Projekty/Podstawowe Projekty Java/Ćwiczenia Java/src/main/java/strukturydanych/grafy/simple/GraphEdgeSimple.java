package strukturydanych.grafy.simple;


public class GraphEdgeSimple {
	int weight;
	GraphNodeSimple target;
	GraphNodeSimple source;
	
	public GraphEdgeSimple(GraphNodeSimple source, GraphNodeSimple target, int weight) {
		this.weight = weight;
		this.target = target;
		this.source = source;
	}
	
}
