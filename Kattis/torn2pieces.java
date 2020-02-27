import java.util.*;

public class torn2pieces {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numPieces = in.nextInt();in.nextLine();
		HashMap<String, HashSet<String>> adjList = new HashMap<>();
		HashSet<String> visited = new HashSet<>();
		HashMap<String, String> childToParent = new HashMap<>();
		
		for(int n = 0; n < numPieces; ++n) {
			String[] input = in.nextLine().split(" ");
			for(int i = 1; i < input.length; ++i) {
				HashSet<String> neighbors = adjList.get(input[0]);
				if(neighbors == null) {
					neighbors = new HashSet<>();
					adjList.put(input[0], neighbors);
				}
				neighbors.add(input[i]);
				
				neighbors = adjList.get(input[i]);
				if(neighbors == null) {
					neighbors = new HashSet<>();
					adjList.put(input[i], neighbors);
				}
				neighbors.add(input[0]);
			}
		}
		
		String start = in.next();
		String dest = in.next();
		
		Queue<String> queue = new LinkedList<String>();
		queue.add(start);
		while(queue.size() != 0) {
			String curr = queue.poll();
			if(curr.equals(dest)) break;
			visited.add(curr);
			HashSet<String> neighbors = adjList.get(curr);
			if(neighbors == null) continue;
			for(String nextStation: neighbors) {
				if(!visited.contains(nextStation)) {
					childToParent.put(nextStation, curr);
					queue.add(nextStation);
				}
			}
		}
		
		if(childToParent.get(dest) == null) {
			System.out.println("no route found");
		} else {
			Stack<String> stack = new Stack<>();
			String curr = dest;
			while(curr != null) {
				stack.add(curr);
				curr = childToParent.get(curr);
			}
			
			while(stack.size() > 1) {
				System.out.print(stack.pop() + " ");
			}
			System.out.println(stack.pop());
		}
		
	}
}