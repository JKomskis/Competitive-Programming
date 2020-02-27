import java.util.*;

public class UVa12176 {
	public static List<List<Edge>> adjList;
	public static List<List<Edge>> mstAdjList;

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		for(int c = 1; c <= cases; ++c) {
			int n = in.nextInt();
			int r = in.nextInt();
			
			adjList = new ArrayList<>();
			mstAdjList = new ArrayList<>();
			for(int i = 0; i < n+1; ++i) {
				adjList.add(new ArrayList<Edge>());
				mstAdjList.add(new ArrayList<Edge>());
			}
			for(int i = 0; i < r; ++i) {
				int a = in.nextInt();
				int b = in.nextInt();
				int l = in.nextInt();
				adjList.get(a).add(new Edge(a, b, l));
				adjList.get(b).add(new Edge(b, a, l));
			}
			
			prims();
			/*for(List<Edge> neighbors: mstAdjList) {
				for(Edge e: neighbors) {
					System.out.print("[" + e.src + " " + e.dest + " " + e.cost + "] ");
				}
				System.out.println();
			}*/
			
			System.out.println("Case " + c);
			int q = in.nextInt();
			for(int i = 0; i < q; ++i) {
				int k = in.nextInt();
				int t = in.nextInt();
				
				boolean[] visited = new boolean[mstAdjList.size()];
				visited[k] = true;
				int maxCost = dfs(k, t, visited);
				System.out.println(maxCost);
			}
			System.out.println();
		}
	}
	
	public static void prims() {
		boolean[] visited = new boolean[adjList.size()];
		
		PriorityQueue<Edge> pq = new PriorityQueue<>();
		pq.add(new Edge(1, 1, 0));
		while(!pq.isEmpty()) {
			Edge curr = pq.poll();
			
			if(visited[curr.dest]) {
				continue;
			}
			visited[curr.dest] = true;
			
			mstAdjList.get(curr.src).add(curr);
			mstAdjList.get(curr.dest).add(new Edge(curr.dest, curr.src, curr.cost));
			for(Edge neighbor: adjList.get(curr.dest)) {
				if(!visited[neighbor.dest]) {
					pq.add(neighbor);
				}
			}
		}
	}
	
	public static int dfs(int curr, int dest, boolean[] visited) {
		int maxCost = Integer.MIN_VALUE;
		for(Edge neighbor: mstAdjList.get(curr)) {
			if(neighbor.dest == dest) {
				return neighbor.cost;
			}
			
			if(!visited[neighbor.dest]) {
				visited[neighbor.dest] = true;
				int dfsCost = dfs(neighbor.dest, dest, visited);
				if(dfsCost != Integer.MIN_VALUE) {
					dfsCost = Math.max(dfsCost, neighbor.cost);
				}
				maxCost = Math.max(maxCost, dfsCost);
			}
		}
		return maxCost;
	}
}

class Edge implements Comparable<Edge> {
	public int src, dest, cost;
	public Edge(int s, int d, int c) {
		src = s;
		dest = d;
		cost = c;
	}
	
	public int compareTo(Edge other) {
		return this.cost - other.cost;
	}
}