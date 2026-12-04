package strukturydanych.grafy.simple;

import strukturydanych.grafy.H;

import java.util.LinkedList;
import java.util.List;

public class GraphNodeSimple {
	int id;
	List<GraphEdgeSimple> edges = new LinkedList<GraphEdgeSimple>();
	char label;
	
	boolean inTree;
	
	public GraphNodeSimple(int id, char label) {
		this.id = id;
		this.label = label;
	}

	public void printNode() {
		H.p("GraphNode " + id + " " + label);
		H.pn();
		H.p("EDGES: ");
		for(GraphEdgeSimple ge : this.edges) {
			H.p("W"+ge.weight);
			H.p(" ");
			H.p((id == ge.target.id)?ge.source.id:ge.target.id);
			H.p(" - ");
		}
		H.pn();
	}
	
	
	
}
