import java.util.*;

public class P49 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		List<Point> points = new ArrayList<>();
		while(in.hasNext()) {
			String[] coords = in.nextLine().trim().split(",");
			points.add(new Point(Integer.parseInt(coords[0]), Integer.parseInt(coords[1]), Integer.parseInt(coords[2]), Integer.parseInt(coords[3])));
		}
		
		Map<Point, List<Point>> adjList = new HashMap<>();
		for(Point p: points) {
			adjList.put(p, new ArrayList<>());
		}
		
		for(int i = 0; i < points.size(); ++i) {
			for(int j = 0; j < points.size(); ++j) {
				if(i == j) continue;
				if(points.get(i).dist(points.get(j)) <= 3) {
					adjList.get(points.get(i)).add(points.get(j));
				}
			}
		}
		
		Set<Point> seen = new HashSet<>();
		int constellations = 0;
		for(Point p: points) {
			if(seen.contains(p)) continue;
			++constellations;
			seen.add(p);
			dfs(adjList, p, seen);
		}
		
		System.out.println(constellations);
	}
	
	public static void dfs(Map<Point, List<Point>> adjList, Point start, Set<Point> seen) {
		seen.add(start);
		for(Point neighbor: adjList.get(start)) {
			if(!seen.contains(neighbor)) {
				dfs(adjList, neighbor, seen);
			}
		}
	}
}

class Point {
		public int x, y, z, a;
		public Point(int xx, int yy, int zz, int aa) {
			x = xx;
			y = yy;
			z = zz;
			a = aa;
		}
		
		public int dist(Point other) {
			return Math.abs(x-other.x) + Math.abs(y-other.y) + Math.abs(z-other.z) + Math.abs(a-other.a);
		}
}