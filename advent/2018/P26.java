import java.util.*;
import java.awt.Point;

public class P26 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		char[][] map = new char[150][150];
		//char[][] map = new char[6][13];
		Map<Point, Integer> carts = new HashMap<>();
		Map<Point, Integer> oriens = new HashMap<>();
		
		for(int i = 0; i < map.length; ++i) {
			String line = in.nextLine();
			line = line.substring(0, line.length());
			map[i] = line.toCharArray();
			
			for(int j = 0; j < map[i].length; ++j) {
				if(map[i][j] == 'v') {
					carts.put(new Point(j, i), 0);
					oriens.put(new Point(j, i), 2);
					map[i][j] = '|';
				} else if(map[i][j] == '^') {
					carts.put(new Point(j, i), 0);
					oriens.put(new Point(j, i), 0);
					map[i][j] = '|';
				} else if(map[i][j] == '>') {
					carts.put(new Point(j, i), 0);
					oriens.put(new Point(j, i), 1);
					map[i][j] = '-';
				} else if(map[i][j] == '<') {
					carts.put(new Point(j, i), 0);
					oriens.put(new Point(j, i), 3);
					map[i][j] = '-';
				}
			}
			
		}
		
		int numCarts = carts.size();
		
		boolean done = false;
		while(carts.size() > 1) {
			List<Point> cartLocs = new ArrayList<>(carts.keySet());
			Collections.sort(cartLocs, (p1, p2) -> {
				if(p1.y < p2.y) return -1;
				else if(p1.y > p2.y) return 1;
				else if(p1.x < p2.x) return -1;
				else return 1;
			});
			
			System.out.println(cartLocs);
			System.out.println(carts);
			System.out.println(oriens);
			
			for(Point p: cartLocs) {
				if(!oriens.containsKey(p)) continue;
				Point nextLoc = new Point(p);
				int orien = oriens.get(p);
				if(orien == 2) {
					nextLoc.y += 1;
				} else if(orien == 0) {
					nextLoc.y -= 1;
				} else if(orien == 1) {
					nextLoc.x += 1;
				} else if(orien == 3) {
					nextLoc.x -= 1;
				}
				
				System.out.println("curr loc " + p + " " + map[p.y][p.x]);
				System.out.println("next loc " + nextLoc + " " + map[nextLoc.y][nextLoc.x]);
				
				boolean collision = false;
				if(carts.containsKey(nextLoc)) {
					carts.remove(nextLoc);
					oriens.remove(nextLoc);
					System.out.println("removing " + nextLoc);
					collision = true;
				} else if(map[nextLoc.y][nextLoc.x] == '/') {
					if(orien == 2) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), 3);
					} else if(orien == 1) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), 0);
					} else if(orien == 0) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), 1);
					} else if(orien == 3) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), 2);
					}
				} else if(map[nextLoc.y][nextLoc.x] == '\\') {
					if(orien == 2) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), 1);
					} else if(orien == 1) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), 2);
					} else if(orien == 0) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), 3);
					} else if(orien == 3) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), 0);
					}
				} else if(map[nextLoc.y][nextLoc.x] == '+') {
					int cart = carts.get(p);
					if(cart == 0) {
						int newOrien = orien-1;
						if(newOrien < 0) newOrien += 4;
						oriens.put(new Point(nextLoc.x, nextLoc.y), newOrien);
					} else if(cart == 1) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), orien);
					} else if(cart == 2) {
						oriens.put(new Point(nextLoc.x, nextLoc.y), (orien+1)%4);
					}
					
					carts.put(p, (carts.get(p)+1)%3);
				} else {
					oriens.put(new Point(nextLoc.x, nextLoc.y), orien);
				}
				
				if(!collision) carts.put(new Point(nextLoc.x, nextLoc.y), carts.get(p));
				carts.remove(p);
				oriens.remove(p);
			}
		}
		
		System.out.println(carts);
		
	}

}