package strukturydanych.grafy.simple;

import strukturydanych.grafy.H;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;

public class GraphSimple {
	
	Map<Integer, GraphNodeSimple> nodes = new HashMap<Integer, GraphNodeSimple>();
	
	public void insertNode(int id, char label) {
		this.nodes.put(id, new GraphNodeSimple(id, label));
	}
	
	public void insertEdge(int from, int to, int weight) throws Exception {
		GraphNodeSimple f = this.nodes.get(from);
		GraphNodeSimple t = this.nodes.get(to);
		if(f == null || t == null) {
			throw new Exception("Brak wezla grafu.");
		}
		for(GraphEdgeSimple ge : f.edges) {
			if(ge.target == t || ge.source == t) {
				throw new Exception("Juz jest taka krawedz.");
			}
		}
		GraphEdgeSimple ge = new GraphEdgeSimple(f, t, weight);
		f.edges.add(ge);
		t.edges.add(ge);
	}
	
	public void printGraph() {
		H.p("Graph:");
		H.pn();
		for(GraphNodeSimple gn : this.nodes.values()) {
			gn.printNode();
		}
	}
	
	static public GraphSimple getSampleGraph(int n, int size) {
		GraphSimple graph = new GraphSimple();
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
					for(int j = 0; j < size; ++j) {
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
	
	private static void addEdge(List<GraphEdgeSimple> list, GraphEdgeSimple edge) {
		int i = 0;
		while(i < list.size() && list.get(i).weight < edge.weight) {
			++i;
		}
		list.add(i, edge);
	}
	
	public void PrimsAlgorithm(GraphNodeSimple start) {
		for(GraphNodeSimple n : this.nodes.values()) {
			n.inTree = false;
		}
		start.inTree = true;
		Set<GraphNodeSimple> tree = new HashSet<GraphNodeSimple>();
		tree.add(start);
		Set<GraphEdgeSimple> eTree = new HashSet<GraphEdgeSimple>();
		List<GraphEdgeSimple> list = new LinkedList<GraphEdgeSimple>();
		for(GraphEdgeSimple ge : start.edges) {
			addEdge(list, ge);
		}
		//teraz mamy w tree poczatkowy wezel, liste krawedzi incydentnych z nim w uporzadkowanej liscie
		while(!list.isEmpty()) {
			GraphEdgeSimple minEdge = list.remove(0);
			GraphNodeSimple newNode = null;
			if(!tree.contains(minEdge.source)) {
				newNode = minEdge.source;
			} else if(!tree.contains(minEdge.target)) {
				newNode = minEdge.target;
			}
			if(newNode != null) {
				eTree.add(minEdge);
				tree.add(newNode);
				for(GraphEdgeSimple ge : newNode.edges) {
					addEdge(list, ge);
				}
			}
		}
		//wypisanie listy krawedzi
		H.p("Algorytm Prima:");
		for(GraphEdgeSimple ge : eTree) {
			H.p(ge.source.id);
			H.p("-");
			H.p(ge.target.id);
			H.p("|");
		}
		H.pn();
		
	}
	
	private void HamiltonRec(List<GraphNodeSimple> cycle) {
		GraphNodeSimple node = cycle.get(cycle.size() - 1);
		if(cycle.size() == this.nodes.size()) {
			//sprawdzenie czy jest ostatnia krawedz i jesli tak, to wypisanie cyklu
			H.p(".");
			GraphNodeSimple first = cycle.get(0);
			boolean hasLastEdge = false;
			for(GraphEdgeSimple ge : node.edges) {
				if(ge.source == first || ge.target == first) {
					hasLastEdge = true;
					break;
				}
			}
			if(hasLastEdge) {
				for(GraphNodeSimple n : cycle) {
					H.p(n.id);
					H.p("-");
				}
				H.pn();
			}
			cycle.remove(cycle.size() - 1);
		} else {
			//przegladanie wszystkich krawedzi wychodzacych z node i rekurencyjne wywolanie po dodaniu do cycle
			for(GraphEdgeSimple ge : node.edges) {
				GraphNodeSimple target = (ge.target == node)?ge.source:ge.target;
				if(cycle.contains(target)) {
					continue;
				} else {
					cycle.add(target);
					this.HamiltonRec(cycle);
				}
			}
			cycle.remove(cycle.size() - 1);
		}
	}
	
	public void Hamilton() {
		List<GraphNodeSimple> cycle = new ArrayList<GraphNodeSimple>(this.nodes.size());
		int startInt = this.nodes.keySet().iterator().next();
		GraphNodeSimple start = this.nodes.get(startInt);
		cycle.add(start);
		this.HamiltonRec(cycle);
	}
	
	
}
