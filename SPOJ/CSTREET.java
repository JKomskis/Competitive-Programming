import java.util.*;

public class CSTREET {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases-- > 0) {
			int pavePrice = in.nextInt();
			int numNodes = in.nextInt();
			int numEdges = in.nextInt();
			int totalCost = 0;
			
			Edge[] edges = new Edge[numEdges];
			for(int i = 0; i < numEdges; ++i) {
				edges[i] = new Edge(in.nextInt(), in.nextInt(), in.nextInt());
			}
			Arrays.sort(edges);
			
			int[] reps = new int[numNodes + 1];
			for(int i = 0; i < reps.length; ++i) {
				reps[i] = i;
			}
			
			int edgesNeeded = numNodes-1;
			for(int e = 0; e < numEdges && edgesNeeded != 0; ++e) {
				if(find(reps, edges[e].from) != find(reps, edges[e].to)) {
					totalCost += edges[e].cost * pavePrice;
					--edgesNeeded;
					union(reps, edges[e].from, edges[e].to);
				}
			}
			
			System.out.println(totalCost);
			
			
		}
	}
	
	public static int find(int[] reps, int x) {
		while(reps[x] != x) {
			x = reps[x];
		}
		return x;
	}
	
	public static void union(int[] reps, int x, int y) {
		x = find(reps, x);
		y = find(reps, y);
		reps[y] = x;
	}
}

class Edge implements Comparable<Edge> {
	int from;
	int to;
	int cost;
	
	public Edge(int f, int t, int c) {
		from = f;
		to = t;
		cost = c;
	}
	
	public int compareTo(Edge other) {
		return this.cost - other.cost;
	}
}