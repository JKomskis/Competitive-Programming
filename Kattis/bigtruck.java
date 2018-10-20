import java.util.*;

public class bigtruck {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numNodes = in.nextInt();
		Vertex[] graph = new Vertex[numNodes+1];
		boolean[] visited = new boolean[numNodes+1];
		for(int n = 1; n < numNodes+1; ++n) {
			graph[n] = new Vertex(n, in.nextInt());
		}
		
		int numEdges = in.nextInt();
		for(int e = 0; e < numEdges; ++e) {
			int a = in.nextInt();
			int b = in.nextInt();
			int d = in.nextInt();
			
			graph[a].neighbors.add(new Edge(b, d));
			graph[b].neighbors.add(new Edge(a, d));
		}
		
		graph[1].dist = 0;
		PriorityQueue<Vertex> pq = new PriorityQueue<>();
		pq.add(graph[1]);
		while(pq.size() != 0 && !visited[numNodes]) {
			//System.out.println(pq);
			Vertex curr = pq.poll();
			
			if(visited[curr.id]) continue;
			//System.out.println(curr.id + " " + curr.items);
			
			visited[curr.id] = true;
			graph[curr.id] = curr;
			for(Edge e: curr.neighbors) {
				if(!visited[e.dest]){
					Vertex newVertex = new Vertex(e.dest, curr.items + graph[e.dest].items);
					newVertex.dist = curr.dist + e.dist;
					newVertex.neighbors = graph[e.dest].neighbors;
					
					pq.add(newVertex);
				}
			}
		}
		
		if(graph[numNodes].dist == Integer.MAX_VALUE) {
			System.out.println("impossible");
		} else {
			System.out.println(graph[numNodes].dist + " " + graph[numNodes].items);
		}
	}
}

class Vertex implements Comparable<Vertex>{
	public int id;
	public int dist;
	public int items;
	public LinkedList<Edge> neighbors;
	
	public Vertex(int id, int i) {
		this.id = id;
		dist = Integer.MAX_VALUE;
		items = i;
		neighbors = new LinkedList<>();
	}
	
	public int compareTo(Vertex other) {
		if(this.dist < other.dist) {
			return -1;
		} else if(this.dist > other.dist) {
			return 1;
		} else if(this.items < other.items) {
			return 1;
		} else {
			return -1;
		}
	}
	
	public String toString() {
		return "ID: " + id + " dist: " + dist + " items: " + items;
	}
}

class Edge {
	public int dest;
	public int dist;
	public Edge(int dest, int dist) {
		this.dest = dest;
		this.dist = dist;
	}
}