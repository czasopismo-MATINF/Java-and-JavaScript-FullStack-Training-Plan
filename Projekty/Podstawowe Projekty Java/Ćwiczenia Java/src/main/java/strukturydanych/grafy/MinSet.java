package strukturydanych.grafy;

import java.util.HashSet;
import java.util.Iterator;

public class MinSet extends HashSet<GraphNode> {

	public GraphNode getMinimalElement() throws Exception {
		Iterator<GraphNode> it = this.iterator();
		if(!it.hasNext()) throw new Exception("Zbior jest pusty.");
		GraphNode el = it.next();
		while(it.hasNext()) {
			GraphNode n = it.next();
			if(el.D == -1) {
				el = n;
			} else {
				if(n.D != -1) {
					if(n.D < el.D) {
						el = n;
					}
				}
			}
		}
		this.remove(el);
		return el;
	}
	
}
