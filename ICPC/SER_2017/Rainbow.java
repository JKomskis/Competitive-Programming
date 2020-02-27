import java.util.*;

public class Rainbow{
	
	static ArrayList<ArrayList<Edge>> graph;
	static HashMap<Pair, Integer> map;
	
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int n = in.nextInt();
		int n1 = n+1;
		
		graph = new ArrayList<ArrayList<Edge>>(n1);
		for(int i = 0; i < n1; ++i){
			graph.add(i, new ArrayList<Edge>());
		}
		
		for(int i = 0; i < n-1; ++i){
			int source = in.nextInt();
			int dest = in.nextInt();
			int color = in.nextInt();
			graph.get(source).add(new Edge(dest, color));
			graph.get(dest).add(new Edge(source, color));
		}
		
		map = new HashMap<Pair, Integer>();
		
		ArrayList<Integer> superIntersections = new ArrayList<Integer>();
		//boolean skip[] = new boolean[n1];
		
		start_loc:
		for(int i = 1; i < n1; ++i){
			for(int j = 1; j < n1; ++j){
				//System.out.println(i + " " + j);
				//if(skip[i]) continue start_loc;
				if(dfs(i, j, 0) == -1){
					//skip[j] = true;
					continue start_loc;
				}
			}
			//System.out.println(i + " super");
			superIntersections.add(i);
		}
		
		System.out.println(superIntersections.size());
		for(int i = 0; i < superIntersections.size(); ++i){
			System.out.println(superIntersections.get(i));
		}
	}
	
	public static int dfs(int source, int dest, int color){		
		//System.out.println("source " + source + " dest " + dest);
		if(source == dest){
			map.put(new Pair(source, dest), color);
			return color;
		}
		
		ArrayList<Edge> neighbors = graph.get(source);
		for(Edge e : neighbors){
			if(color != e.color){
				int temp = dfs(e.dest, dest, e.color);
				if(temp != -1)
					return temp;
			}
		}
		
		//lastColor = curr.color;
		
		return -1;
	}
	
}

class Edge{
	public int dest;
	public int color;
	public Edge(int d, int c){
		dest = d;
		color = c;
	}
}

class Pair implements Comparable{
	public int a;
	public int b;
	public Pair(int x, int y){
		a = x;
		b = y;
	}
	public int compareTo(Object other){
		Pair o = (Pair)(other);
		if(a == o.a && b == o.b)
			return 0;
		return -1;
	}
}