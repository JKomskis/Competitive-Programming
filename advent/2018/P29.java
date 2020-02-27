import java.util.*;
import java.awt.Point;

public class P29 {
	static int startingHealth = 200;
	static int attackPower = 3;
	static char[][] map;
	static Map<Point, Integer> elves;
	static Map<Point, Integer> goblins;
	static int[] dx = {0, -1, 1, 0};
	static int[] dy = {-1, 0, 0, 1};
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		map = new char[32][32];
		elves = new HashMap<>();
		goblins = new HashMap<>();
		
		for(int y = 0; y < map.length; ++y) {
			map[y] = in.next().toCharArray();
			
			for(int x = 0; x < map[0].length; ++x) {
				if(map[y][x] == 'E') {
					map[y][x] = '.';
					elves.put(new Point(x, y), startingHealth);
				} else if(map[y][x] == 'G') {
					map[y][x] = '.';
					goblins.put(new Point(x, y), startingHealth);
				}
			}
		}
		
		int round = 0;
		while(!elves.isEmpty() && !goblins.isEmpty()) {
			List<Point> units = new ArrayList<>();
			units.addAll(elves.keySet());
			units.addAll(goblins.keySet());
			Collections.sort(units, (p1, p2) -> {
				if(p1.y < p2.y) return -1;
				if(p1.y > p2.y) return 1;
				if(p1.x < p2.x) return -1;
				return 1;
			});
			for(Point p: units) {
				//System.out.println(units);
				//System.out.println(p);
				if(elves.containsKey(p)) {
					Point nextDirection = getNextDirection(p, new HashSet<>(goblins.keySet()));
					if(!nextDirection.equals(new Point(0, 0))){
						elves.put(new Point(p.x+nextDirection.x, p.y+nextDirection.y), elves.get(p));
						elves.remove(p);
					}
					
					Point newLoc = new Point(p.x+nextDirection.x, p.y+nextDirection.y);
					Point target = null;
					for(int i = 0; i < dx.length; ++i) {
						Point newPoint = new Point(newLoc.x+dx[i], newLoc.y+dy[i]);
						if(goblins.containsKey(newPoint) &&
							(target == null
							|| goblins.get(newPoint) < goblins.get(target)
							|| (goblins.get(newPoint) == goblins.get(target) && readingOrder(newPoint, target) < 0))) {
							target = newPoint;
						}
					}
					
					if(target != null) {
						goblins.put(target, goblins.get(target)-3);
						if(goblins.get(target) <= 0) {
							goblins.remove(target);
						}
					}
				} else if(goblins.containsKey(p)) {
					Point nextDirection = getNextDirection(p, new HashSet<>(elves.keySet()));
					if(!nextDirection.equals(new Point(0, 0))){
						goblins.put(new Point(p.x+nextDirection.x, p.y+nextDirection.y), goblins.get(p));
						goblins.remove(p);
					}
					
					Point newLoc = new Point(p.x+nextDirection.x, p.y+nextDirection.y);
					Point target = null;
					for(int i = 0; i < dx.length; ++i) {
						Point newPoint = new Point(newLoc.x+dx[i], newLoc.y+dy[i]);
						if(elves.containsKey(newPoint) && 
							(target == null
							|| elves.get(newPoint) < elves.get(target)
							|| (elves.get(newPoint) == elves.get(target) && readingOrder(newPoint, target) < 0))) {
							target = newPoint;
						}
					}
					
					if(target != null) {
						elves.put(target, elves.get(target)-3);
						if(elves.get(target) <= 0) {
							elves.remove(target);
						}
					}
				}
			}
			
			System.out.println(elves);
			System.out.println(goblins);
			System.out.println("Post Round " + round);
			for(int y = 0; y < map.length; ++y) {
				for(int x = 0; x < map[0].length; ++x) {
					if(elves.containsKey(new Point(x, y))) {
						System.out.print('E');
					} else if(goblins.containsKey(new Point(x, y))) {
						System.out.print('G');
					} else {
						System.out.print(map[y][x]);
					}
				}
				System.out.print(" ");
				for(int x = 0; x < map[0].length; ++x) {
					if(elves.containsKey(new Point(x, y))) {
						System.out.print("E(" + elves.get(new Point(x, y)) + ") ");
					}
					if(goblins.containsKey(new Point(x, y))) {
						System.out.print("G(" + goblins.get(new Point(x, y)) + ") ");
					}
				}
				System.out.println();
			}
			
			//if(!elves.isEmpty() && !goblins.isEmpty()) ++round;
			++round;
		}
		
		--round;
		int totalHitPoints = 0;
		if(elves.isEmpty()) {
			for(Integer hitPoints: goblins.values()) {
				totalHitPoints += hitPoints;
			}
		} else if(goblins.isEmpty()) {
			for(Integer hitPoints: elves.values()) {
				totalHitPoints += hitPoints;
			}
		}
		
		System.out.println(round + " " + totalHitPoints);
		System.out.println(round * totalHitPoints);
	}
	
	public static Point getNextDirection(Point start, Set<Point> endPoints) {
		System.out.println("endPoints " + endPoints);
		endPoints = fixEndpoints(start, endPoints);
		System.out.println("endPoints " + endPoints);
		Point[][] lastPoint = new Point[32][32];
		Set<Point> visited = new HashSet<>();
		Queue<Point> queue = new LinkedList<>();

		queue.add(start);
		visited.add(start);
		
		Point end = null;
		
		System.out.println(start);
		if(endPoints.contains(start)){
			System.out.println("no move");
			return new Point(0, 0);
		}
			
		while(!queue.isEmpty()) {
			Point curr = queue.poll();
			/*if(start.y == 4 && start.x == 7) {
				System.out.println(curr);
			}*/
			
			for(int p = 0; p < dx.length; ++p) {
				Point newPoint = new Point(curr.x+dx[p], curr.y+dy[p]);
				/*if(start.y == 4 && start.x == 7) {
					System.out.println("new pt " + newPoint);
				}*/
				if(newPoint.y < 0 || newPoint.y >= map.length || newPoint.x < 0 || newPoint.x >= map[0].length) continue;
				
				if(endPoints.contains(newPoint)) {
					/*if(start.y == 4 && start.x == 7) {
						System.out.println("end " + curr);
					}*/
					end = newPoint;
					lastPoint[newPoint.y][newPoint.x] = curr;
					break;
				} else if(map[newPoint.y][newPoint.x] == '.' && !visited.contains(newPoint) && !elves.containsKey(newPoint) && !goblins.containsKey(newPoint)) {
					queue.add(newPoint);
					visited.add(newPoint);
					lastPoint[newPoint.y][newPoint.x] = curr;
				}
			}
			if(end != null) {
					break;
			}
		}
		
		//System.out.println(endPoints);
		//System.out.println(start + " " + end);
		if(end == null || start == end) return new Point(0, 0);
		
		/*for(int y = 0; y < lastPoint.length; ++y) {
			for(int x = 0; x < lastPoint[0].length; ++x) {
				System.out.print(lastPoint[y][x]);
			}
			System.out.println();
		}*/
		
		Point curr = end;
		while(lastPoint[curr.y][curr.x] != start) {
			//System.out.println(curr);
			curr = lastPoint[curr.y][curr.x];
		}
		
		return new Point(curr.x-start.x, curr.y-start.y);
		
		
	}
	
	public static int readingOrder(Point p1, Point p2) {
		if(p1.y < p2.y) return -1;
		if(p1.y > p2.y) return 1;
		if(p1.x < p2.x) return -1;
		if(p1.x > p2.x) return 1;
		return 0;
	}
	
	public static Set<Point> fixEndpoints(Point start, Set<Point> endpoints) {
		Set<Point> fixed = new HashSet<>();
		
		for(Point p: endpoints) {
			for(int i = 0; i < dx.length; ++i) {
				Point np = new Point(p.x + dx[i], p.y + dy[i]);
				if(map[np.y][np.x] == '.' && (np.equals(start) || (!elves.containsKey(np) && !goblins.containsKey(np)))) {
					fixed.add(np);
				}
			}
		}
		
		return fixed;
	}
}