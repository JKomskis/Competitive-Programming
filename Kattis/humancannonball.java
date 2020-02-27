import java.util.*;

public class humancannonball {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		Point a = new Point(in.nextDouble(), in.nextDouble());
		Point b = new Point(in.nextDouble(), in.nextDouble());
		int numCannons = in.nextInt();
		Point[] cannons = new Point[numCannons];
		for(int i = 0; i < numCannons; ++i) {
			cannons[i] = new Point(in.nextDouble(), in.nextDouble());
		}
		
		double[][] adjMat = new double[numCannons+2][numCannons+2];
		
		adjMat[0][1] = a.dist(b)/5;
		adjMat[1][0] = adjMat[0][1];
		for(int c = 2; c < adjMat[0].length; ++c) {
			adjMat[0][c] = a.dist(cannons[c-2])/5;
			adjMat[c][0] = adjMat[0][c];
		}
		
		adjMat[1][1] = 0;
		for(int c = 2; c < adjMat[0].length; ++c) {
			adjMat[1][c] = 2 + Math.abs(50 - b.dist(cannons[c-2]))/5;
			adjMat[c][1] = adjMat[1][c];
		}
		
		for(int r = 2; r < adjMat.length; ++r) {
			for(int c = 2; c < adjMat[0].length; ++c) {
				if(r == c) adjMat[r][c] = 0;
				else adjMat[r][c] = 2 + Math.abs(50 - cannons[r-2].dist(cannons[c-2]))/5;
			}
		}
		
		/*for(int r = 0; r < adjMat.length; ++r) {
			for(int c = 0; c < adjMat[0].length; ++c) {
				System.out.print(adjMat[r][c] + " ");
			}
			System.out.println();
		}*/
		
		boolean[] visited = new boolean[numCannons+2];
		double[] dist = new double[numCannons+2];
		for(int i = 0; i < dist.length; ++i) {
			dist[i] = Integer.MAX_VALUE;
		}
		dist[0] = 0;
		int curr = 0;
		while(curr != 1) {
			//System.out.println(curr + " " + dist[curr]);
			visited[curr] = true;
			
			double minDist = Integer.MAX_VALUE;
			int minPoint = -1;
			for(int r = 0; r < adjMat.length; ++r) {
				if(visited[r]) continue;
				double newDist = dist[curr] + adjMat[r][curr];
				//System.out.println(r + " " + newDist);
				dist[r] = Math.min(dist[r], newDist);
				if(dist[r] < minDist) {
					minDist = dist[r];
					minPoint = r;
				}
			}
			
			curr = minPoint;
		}
		
		System.out.println(dist[1]);
	}
}

class Point {
	public double x, y;
	
	public Point(double x, double y) {
		this.x = x;
		this.y = y;
	}
	
	public double dist(Point other) {
		return Math.sqrt( (this.x-other.x)*(this.x-other.x) + (this.y-other.y)*(this.y-other.y));
	}
}