import java.util.*;

public class UVa10113 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		Graph g = new Graph();
		
		String input = in.next();
		while(!input.equals(".")) {
			//add conversion
			if(input.equals("!")) {
				long fromAmt = in.nextInt();
				String fromItem = in.next();
				//ignore =
				in.next();
				long toAmt = in.nextInt();
				String toItem = in.next();
				
				g.add(fromItem, new Edge(toItem, new Ratio(fromAmt, toAmt)));
				g.add(toItem, new Edge(fromItem, new Ratio(toAmt, fromAmt)));
			//query
			} else if(input.equals("?")) {
				String source = in.next();
				//ignore =
				in.next();
				String sink = in.next();
				
				g.dfs(source, sink);
			}
		
			input = in.next();
		}
	}
}

class Graph {
	private HashMap<String, List<Edge>> adjList;
	
	public Graph() {
		adjList = new HashMap<>();
	}
	
	public void add(String source, Edge edge) {
		List<Edge> edges = adjList.getOrDefault(source, new LinkedList<>());
		edges.add(edge);
		adjList.put(source, edges);
	}
	
	public void dfs(String source, String sink) {
		Set<String> visited = new HashSet<>();
		visited.add(source);
		Ratio finalRatio = doDfs(source, sink, new Ratio(1, 1), visited);
		
		if(finalRatio.a == 0 && finalRatio.b == 0) {
			System.out.println("? " + source + " = ? " + sink);
		} else {
			System.out.println(finalRatio.a + " " + source + " = " + finalRatio.b + " " + sink);
		}
	}
	
	public Ratio doDfs(String source, String sink, Ratio exchangeRate, Set<String> visited) {
		List<Edge> edges = adjList.getOrDefault(source, new LinkedList<>());
		for(Edge e: edges) {
			if(visited.contains(e.to)) continue;
			
			Ratio newExchangeRate = new Ratio(exchangeRate);
			newExchangeRate.connect(e.exchangeRate);
			
			if(e.to.equals(sink)) {
				return newExchangeRate;
			} else {
				Set<String> newVisited = new HashSet<>(visited);
				newVisited.add(source);
				Ratio temp = doDfs(e.to, sink, newExchangeRate, newVisited);
				if(temp.a != 0 || temp.b != 0)
					return temp;
			}
		}
		return new Ratio(0, 0);
	}
	
	public Edge getEdge(String source, String sink) {
		List<Edge> edges = adjList.getOrDefault(source, new LinkedList<>());
		for(Edge e: edges) {
			if(e.to.equals(sink)){
				return e;
			}
		}
		return null;
	}
}

class Edge {
	public String to;
	public Ratio exchangeRate;
	
	public Edge(String to, Ratio exchangeRate) {
		this.to = to;
		this.exchangeRate = exchangeRate;
	}
}

class Ratio {
	public long a;
	public long b;
	
	public Ratio(long a, long b) {
		this.a = a;
		this.b = b;
	}
	
	public Ratio(Ratio other) {
		this.a = other.a;
		this.b = other.b;
	}
	
	public long GCD(long a, long b) { return b==0 ? a : GCD(b, a%b); }
	
	public void connect(Ratio other) {
		a *= other.a;
		long newB = other.b * b;
		
		long gcd = GCD(a, newB);
		
		a /= gcd;
		b = newB / gcd;
	}
}