import java.util.*;

public class CF1106D {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int nodes = in.nextInt();
		int edges = in.nextInt();
		
		Map<Integer, List<Integer>> adjList = new HashMap<>();
		for(int i = 1; i <= nodes; ++i) {
			adjList.put(i, new ArrayList<Integer>());
		}
		
		for(int i = 0; i < edges; ++i) {
			int n1 = in.nextInt();
			int n2 = in.nextInt();
			
			adjList.get(n1).add(n2);
			adjList.get(n2).add(n1);
		}
		
		System.out.print(1);
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		for(int i: adjList.get(1)) {
			pq.add(i);
		}
		boolean[] visited = new boolean[nodes+1];
		int numVisited = 1;
		visited[1] = true;
		while(numVisited < nodes) {
			int curr = pq.poll();
			if(visited[curr]) {
				continue;
			}
			visited[curr] = true;
			++numVisited;
			
			System.out.print(" " + curr);
			
			for(int i: adjList.get(curr)) {
				if(!visited[i])
					pq.add(i);
			}
		}
		
		System.out.println();
	}
}