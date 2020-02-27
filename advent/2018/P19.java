import java.util.*;

public class P19 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		List<Point> points = new ArrayList<>();

		while(in.hasNext()) {
			String line = in.nextLine();
			int x = Integer.parseInt(line.substring(10, 16).trim());
			int y = Integer.parseInt(line.substring(18, 24).trim());
			int dx = Integer.parseInt(line.substring(36, 38).trim());
			int dy = Integer.parseInt(line.substring(40, 42).trim());
			
			//System.out.println(x + " " + y + " " + dx + " " + dy);
			
			x += dx*10000;
			y += dy*10000;
			
			
			points.add(new Point(x, y, dx, dy));
		}
		
		//printMap(points);
		
		int t = 10001;
		
		boolean done = false;
		while(!done) {
			for(Point p: points) {
				p.x += p.dx;
				p.y += p.dy;
			}
			
			int minX = Integer.MAX_VALUE;
			int minY = Integer.MAX_VALUE;
			int maxX = Integer.MIN_VALUE;
			int maxY = Integer.MIN_VALUE;
		
			for(Point p: points) {
				minX = Math.min(minX, p.x);
				minY = Math.min(minY, p.y);
				maxX = Math.max(maxX, p.x);
				maxY = Math.max(maxY, p.y);
			}
			
			if(maxY - minY <= 10) {
				//System.out.println(maxY - minY);
				printMap(points);
				System.out.println(t);
				return;
			}
			++t;
		}
		
		/*for(int time = 0; time < 10; ++time) {
			char[][] map = new char[maxX-minX+1][maxY-minY+1];
			for(Point p: points) {
				int x = p.x + p.dx*t;
				x -= minX;
				int y = p.y + p.dy*t;
				y -= minY;
				
				if(x >= 0 && x < map.length && y >= 0 && y < map[0].length) {
					map[x][y] = '#';
				}
			}
			++t;
			
			for(int i = 0; i < map.length; ++i) {
				for(int j = 0; j < map[0].length; ++j) {
					System.out.print(map[i][j]);
				}
				System.out.println();
			}
			System.out.println("\n\n\n");
		}*/
	}
	
	public static void printMap(List<Point> points) {
		int minX = Integer.MAX_VALUE;
		int minY = Integer.MAX_VALUE;
		int maxX = Integer.MIN_VALUE;
		int maxY = Integer.MIN_VALUE;
		
		for(Point p: points) {
			minX = Math.min(minX, p.x);
			minY = Math.min(minY, p.y);
			maxX = Math.max(maxX, p.x);
			maxY = Math.max(maxY, p.y);
		}
		
		//System.out.println(minX + " " + maxX);
		//System.out.println(minY + " " + maxY);
		
		for(int time = 0; time < 10; ++time) {
			char[][] map = new char[maxX-minX+1][maxY-minY+1];
			
			for(int i = 0; i < map.length; ++i) {
				for(int j = 0; j < map[0].length; ++j) {
					map[i][j] = ' ';
				}
			}
			
			for(Point p: points) {						
				if(p.x-minX >= 0 && p.x-minX < map.length && p.y-minY >= 0 && p.y-minY < map[0].length) {
					map[p.x-minX][p.y-minY] = '#';
				}
			}
			
			for(int j = 0; j < map[0].length; ++j) {
				for(int i = 0; i < map.length; ++i) {
					System.out.print(map[i][j]);
				}
				System.out.println();
			}
			System.out.println("\n\n\n");
		}
	}
}

class Point {
	public int x;
	public int y;
	public int dx;
	public int dy;
	
	public Point(int a, int b, int c, int d) {
		x = a;
		y = b;
		dx = c;
		dy = d;
	}
}