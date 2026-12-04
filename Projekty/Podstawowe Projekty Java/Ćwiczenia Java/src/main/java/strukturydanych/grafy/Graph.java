package strukturydanych.grafy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class Graph {
	
	Map<Integer, GraphNode> nodes = new HashMap<Integer, GraphNode>();
	
	public void insertNode(int id, char label) {
		this.nodes.put(id, new GraphNode(id, label));
	}
	
	public void insertEdge(int from, int to, int weight) throws Exception {
		GraphNode f = this.nodes.get(from);
		GraphNode t = this.nodes.get(to);
		if(f == null || t == null) {
			throw new Exception("Brak wezla grafu.");
		}
		for(GraphEdge ge : f.edgesOut) {
			if(ge.target == t) {
				throw new Exception("Juz jest taka krawedz.");
			}
		}
		GraphEdge ge = new GraphEdge(f, t, weight);
		f.edgesOut.add(ge);
		t.edgesIn.add(ge);
	}
	
	public void printGraph() {
		H.p("Graph:");
		H.pn();
		for(GraphNode gn : this.nodes.values()) {
			gn.printNode();
		}
	}
	
	static public Graph getSampleGraph(int n, int size) {
		Graph graph = new Graph();
		switch(n) {
			case 0 : {
				graph.insertNode(0, 'a');
				graph.insertNode(1, 'b');
				graph.insertNode(2, 'c');
				try {
					graph.insertEdge(0, 1, 10);
					graph.insertEdge(1, 2, 5);
					graph.insertEdge(2, 0, 1);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			} break;
			case 1 : {
				for(int i = 0; i < size; ++i) {
					graph.insertNode(i, 'a');
					Random r = new Random();
					for(int j = 0; j < size/2; ++j) {
						int from = r.nextInt(size);
						int to = r.nextInt(size);
						try {
							if(from != to) graph.insertEdge(from, to, r.nextInt(10));
						} catch (Exception e) {
							// TODO Auto-generated catch block
							//e.printStackTrace();
						}
					}
				}
			} break;
			case 2 : {
				for(int i = 0; i < size; ++i) {
					graph.insertNode(i, 'a');
					Random r = new Random();
					for(int j = 0; j < size/2; ++j) {
						int from = r.nextInt(size);
						int to = r.nextInt(size);
						try {
							if(from != to) graph.insertEdge(from, to, r.nextInt(10));
						} catch (Exception e) {
							// TODO Auto-generated catch block
							//e.printStackTrace();
						}
					}
				}
			}
		}
		return graph;
	}
	
	public void DFSRecur(int node, List<Integer> visited) {
		visited.add(node);
		H.p(" " + node);
		for(GraphEdge ge : this.nodes.get(node).edgesOut) {
			if(!visited.contains(ge.target.id)) {
				DFSRecur(ge.target.id, visited);
			}
		}
	}

	public void DFS(int startNode) {
		List<Integer> visited = new LinkedList<Integer>();
		H.p("DFS:");
		DFSRecur(startNode, visited);
		H.pn();
	}
	
	public void BFS(int startNode) {
		List<Integer> q = new LinkedList<Integer>();
		List<Integer> visited = new LinkedList<Integer>();
		q.add(startNode);
		visited.add(startNode);
		H.p("BFS:");
		H.p(" " + startNode);
		while(!q.isEmpty()) {
			int node = q.remove(0);
			for(GraphEdge ge : this.nodes.get(node).edgesOut) {
				if(!visited.contains(ge.target.id)) {
					q.add(ge.target.id);
					visited.add(ge.target.id);
					H.p(" " + ge.target.id);
				}
			}
		}
		H.pn();
	}
	
	public void Kruskal() {
		
		List<GraphEdge> edges = new ArrayList<GraphEdge>();
		for(GraphNode gn : this.nodes.values()) {
			for(GraphEdge ge : gn.edgesOut) {
				if(edges.isEmpty()) {
					edges.add(ge);
				} else {
					int i = 0;
					while(i < edges.size() && edges.get(i).weight < ge.weight) i++;
					edges.add(i, ge);
				}
				
			}
		}
		//for(GraphEdge ge : edges) {
		//	H.p(" " + ge.weight);
		//}
		Set<GraphEdge> stree = new HashSet<GraphEdge>();
		for(GraphNode gn : this.nodes.values()) {
			gn.kset = new HashSet<GraphNode>();
			gn.kset.add(gn);
		}
		
		while(!edges.isEmpty()) {
			GraphEdge ge = edges.remove(0);
			if(ge.source.kset != ge.target.kset) {
				for(GraphNode gn : ge.target.kset) {
					ge.source.kset.add(gn);
				}
				Set<GraphNode> old = ge.target.kset;
				for(GraphNode gn : old) {
					gn.kset = ge.source.kset;
				}
				stree.add(ge);
			}
		}

		H.p("Kruskal");
		H.pn();
		for(GraphEdge ge : stree) {
			H.p("E" + ge.source.id + "-" + ge.target.id + " ");
		}
		H.pn();
	}

	public void Dijekstra() {
		for(GraphNode gn : this.nodes.values()) {
			gn.D = -1;
			gn.w = null;
		}
		GraphNode start = this.nodes.values().iterator().next();
		start.D = 0;
		for(GraphEdge ge : start.edgesOut) {
			ge.target.D = ge.weight;
			ge.target.w = start;
		}
		MinSet set = new MinSet();
		for(GraphNode n : this.nodes.values()) {
			if(n != start) set.add(n);
		}
		//wlasciwy algorytm
		try {
			GraphNode n = set.getMinimalElement();
			while(n.D != -1) {
				for(GraphEdge ge : n.edgesOut) {
					if(ge.target.D == -1) {
						ge.target.D = n.D + ge.weight;
						ge.target.w = n;
					} else {
						if(ge.target.D > n.D + ge.weight) {
							ge.target.D = n.D + ge.weight;
							ge.target.w = n;
						}
					}
				}
				n = set.getMinimalElement();
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//wypisanie rozwiazania
		H.p("Dijekstra");
		H.pn();
		H.p("Start node: ");
		H.p(start.id);
		H.pn();
		for(GraphNode gn : this.nodes.values()) {
			if(gn.D != -1) {
				H.p(gn.id);
				H.p("-");
				H.p(gn.w == null ? -1 : gn.w.id);
				H.p("|");
			}
		}
		H.pn();
		
	}
	
}
