import java.util.*;

public class UVa10305 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numTasks = in.nextInt();
		int numEdges = in.nextInt();
		
		while( !(numTasks == 0 && numEdges == 0) ) {
			Graph g = new Graph(numTasks);
			
			for(int i = 0; i < numEdges; ++i) {
				int sourceTask = in.nextInt();
				int destTask = in.nextInt();
				
				g.addEdge(sourceTask, destTask);
			}
			
			System.out.println(g.topologicalSort());
			
			numTasks = in.nextInt();
			numEdges = in.nextInt();
		}
		
	}
}

class Graph {
	private List<List<Integer>> adjList;
	
	public Graph(int numNodes) {
		adjList = new ArrayList<>(numNodes);
		for(int i = 0; i < numNodes; ++i) {
			adjList.add(new ArrayList<Integer>());
		}
	}
	
	public void addEdge(int sourceNode, int destNode) {
		adjList.get(sourceNode-1).add(destNode-1);
	}
	
	public List<Integer> getEdges(int node) {
		return adjList.get(node);
	}
	
	public String topologicalSort() {
		Stack<Integer> stack = new Stack<Integer>();
		
		boolean[] visited = new boolean[adjList.size()];
		
		for(int i = 0; i < adjList.size(); ++i) {
			if(!visited[i])
				doTopologicalSort(stack, visited, i);
		}
		
		String sorted = "";
		while(!stack.isEmpty()) {
			sorted += (stack.pop()+1) + " ";
		}
		
		sorted = sorted.trim();
		return sorted;
	}
	
	private void doTopologicalSort(Stack<Integer> stack, boolean[] visited, int node) {
		visited[node] = true;
		
		List<Integer> edges = getEdges(node);
		for(Integer destNode: edges) {
			if(!visited[destNode])
				doTopologicalSort(stack, visited, destNode);
		}
		
		stack.push(node);
	}
}