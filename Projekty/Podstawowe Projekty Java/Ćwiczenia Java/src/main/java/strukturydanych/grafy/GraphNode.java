package strukturydanych.grafy;

import java.util.LinkedList;
import java.util.List;
import java.util.Set;

public class GraphNode {
	int id;
	List<GraphEdge> edgesOut = new LinkedList<GraphEdge>();
	List<GraphEdge> edgesIn = new LinkedList<GraphEdge>();
	char label;
	
	//Kruskal
	Set<GraphNode> kset;
	//Dijekstra
	int D;
	GraphNode w;
	
	public GraphNode(int id, char label) {
		this.id = id;
		this.label = label;
	}

	public void printNode() {
		H.p("GraphNode " + id + " " + label);
		H.pn();
		H.p("OUT: ");
		for(GraphEdge ge : this.edgesOut) {
			H.p("W"+ge.weight);
			H.p(" ");
			H.p(ge.target.id);
			H.p(" - ");
		}
		H.pn();
		H.p("IN: ");
		for(GraphEdge ge : this.edgesIn) {
			H.p("W"+ge.weight);
			H.p(" ");
			H.p(ge.source.id);
			H.p(" - ");
		}
		H.pn();
	}
	
	
	
}
