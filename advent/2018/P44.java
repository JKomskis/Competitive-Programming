import java.util.*;

public class P44 {
	static int[] dx = {0, -1, 1, 0};
	static int[] dy = {-1, 0, 0, 1};
	public static void main(String[] args) {
		int depth = 7863;
		int targetX = 14;
		int targetY = 760;
		
		int[][] erosionLevels = new int[1000][1000];
		char[][] regions = new char[1000][1000];
		erosionLevels[0][0] = (0 + depth) % 20183;
		erosionLevels[targetY][targetX] = (0 + depth) % 20183;
		for(int x = 1; x < erosionLevels[0].length; ++x) {
			erosionLevels[0][x] = (x*16807 + depth) % 20183;
		}
		for(int y = 1; y < erosionLevels.length; ++y) {
			erosionLevels[y][0] = (y*48271 + depth) % 20183;
		}
		
		for(int y = 1; y < erosionLevels.length; ++y) {
			for(int x = 1; x < erosionLevels[0].length; ++x) {
				if(y == targetY && x == targetX) continue; 
				erosionLevels[y][x] = (erosionLevels[y-1][x] * erosionLevels[y][x-1] + depth) % 20183;
			}
		}
		
		
		int risk = 0;
		for(int y = 0; y < 1000; ++y) {
			for(int x = 0; x < 1000; ++x) {
				risk += erosionLevels[y][x] % 3;
				if(erosionLevels[y][x] % 3 == 0) {
					//System.out.print(".");
					regions[y][x] = '.';
				} else if(erosionLevels[y][x] % 3 == 1) {
					//System.out.print("=");
					regions[y][x] = '=';
				} else {
					//System.out.print("|");
					regions[y][x] = '|';
				}
			}
			System.out.println();
		}
		
		boolean[][][] visited = new boolean[1000][1000][3];
		int[][][] dist = new int[1000][1000][3];
		for(int y = 0; y < dist.length; ++y) {
			for(int x = 0; x < dist[0].length; ++x) {
				for(int e = 0; e < dist[0][0].length; ++e) {
					dist[y][x][e] = Integer.MAX_VALUE;
				}
			}
		}
		//equipped 0 - torch, 1 - climbing gear, 2 - neither
		
		PriorityQueue<Vertex> pq = new PriorityQueue<>();
		pq.add(new Vertex(0, 0, 0, 0));
		while(!pq.isEmpty() && !visited[targetY][targetX][0]) {
			Vertex curr = pq.poll();
			if(visited[curr.y][curr.x][curr.equipped]) {
				continue;
			}
			visited[curr.y][curr.x][curr.equipped] = true;
			dist[curr.y][curr.x][curr.equipped] = curr.dist;
			//System.out.println(curr.x + " " + curr.y + " " + curr.equipped + " " + curr.dist);
			if(curr.y == targetY && curr.x == targetX && curr.equipped == 0) {
				break;
			}
			
			if(curr.equipped == 0) {
				if(!visited[curr.y][curr.x][1] && regions[curr.y][curr.x] != '|') {
					pq.add(new Vertex(curr.x, curr.y, curr.dist+7, 1));
				}
				if(!visited[curr.y][curr.x][2] && regions[curr.y][curr.x] != '.') {
					pq.add(new Vertex(curr.x, curr.y, curr.dist+7, 2));
				}
			} else if(curr.equipped == 1) {
				if(!visited[curr.y][curr.x][0] && regions[curr.y][curr.x] != '=') {
					pq.add(new Vertex(curr.x, curr.y, curr.dist+7, 0));
				}
				if(!visited[curr.y][curr.x][2] && regions[curr.y][curr.x] != '.') {
					pq.add(new Vertex(curr.x, curr.y, curr.dist+7, 2));
				}
			} else if(curr.equipped == 2) {
				if(!visited[curr.y][curr.x][0] && regions[curr.y][curr.x] != '=') {
					pq.add(new Vertex(curr.x, curr.y, curr.dist+7, 0));
				}
				if(!visited[curr.y][curr.x][1] && regions[curr.y][curr.x] != '|') {
					pq.add(new Vertex(curr.x, curr.y, curr.dist+7, 1));
				}
			}
			
			for(int p = 0; p < dx.length; ++p) {
				int newY = curr.y + dy[p];
				int newX = curr.x + dx[p];

				if(newX < 0 || newX >= regions[0].length || newY < 0 || newY >= regions.length || visited[newY][newX][curr.equipped]) {
					continue;
				}
				
				if(regions[curr.y][curr.x] == regions[newY][newX]) {
					pq.add(new Vertex(newX, newY, curr.dist+1, curr.equipped));
				} else if(regions[curr.y][curr.x] == '.' && regions[newY][newX] == '=' && curr.equipped == 1) {
					pq.add(new Vertex(newX, newY, curr.dist+1, curr.equipped));
				} else if(regions[curr.y][curr.x] == '=' && regions[newY][newX] == '.' && curr.equipped == 1) {
					pq.add(new Vertex(newX, newY, curr.dist+1, curr.equipped));
				} else if(regions[curr.y][curr.x] == '.' && regions[newY][newX] == '|' && curr.equipped == 0) {
					pq.add(new Vertex(newX, newY, curr.dist+1, curr.equipped));
				} else if(regions[curr.y][curr.x] == '|' && regions[newY][newX] == '.' && curr.equipped == 0) {
					pq.add(new Vertex(newX, newY, curr.dist+1, curr.equipped));
				} else if(regions[curr.y][curr.x] == '=' && regions[newY][newX] == '|' && curr.equipped == 2) {
					pq.add(new Vertex(newX, newY, curr.dist+1, curr.equipped));
				} else if(regions[curr.y][curr.x] == '|' && regions[newY][newX] == '=' && curr.equipped == 2) {
					pq.add(new Vertex(newX, newY, curr.dist+1, curr.equipped));
				}
				
				//System.out.println("Current equipped " + curr.equipped + " new equipped " + equipped);
				//System.out.println("Adding " + newX + " " + newY + " " + (curr.dist+addCost));
			}
		}
		
		System.out.println(dist[targetY][targetX][0]);
	}
}

class Vertex implements Comparable<Vertex> {
	public int x, y, dist, equipped;
	public Vertex(int x, int y, int d, int e) {
		this.x = x;
		this.y = y;
		dist = d;
		equipped = e;
	}
	
	public int compareTo(Vertex other) {
		if(this.dist < other.dist) {
			return -1;
		}
		if(other.dist < this.dist) {
			return 1;
		}
		if(this.equipped == 0) {
			return -1;
		}
		return 0;
	}
}