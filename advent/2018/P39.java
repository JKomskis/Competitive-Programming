import java.util.*;

public class P39 {
	static char[][] map;
	static int startX, startY, minX, maxX, minY, maxY;
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String paths = in.next();
		paths = paths.substring(1, paths.length()-1);
		
		map = new char[1000][1000];
		for(int y = 0; y < map.length; y+=2) {
			for(int x = 0; x < map[0].length; ++x) {
				map[y][x] = '#';
			}
		}
		for(int y = 1; y < map.length; y+=2) {
			for(int x = 0; x < map[0].length; x+=2) {
				map[y][x] = '#';
				map[y][x+1] = '.';
			}
		}
		startX = map[0].length/2 + 1;
		startY = map.length/2 + 1;
		minX = startX-1;
		maxX = startX+1;
		minY = startY-1;
		maxY = startY+1;
		
		buildMap(paths, 0, startX, startY);
		
		System.out.println(startX + " " + startY);
		for(int y = minY-1; y <= maxY+1; ++y) {
			for(int x = minX-1; x <= maxX+1; ++x) {
				if(x == startX && y == startY) {
					System.out.print('X');
				} else {
					System.out.print(map[y][x]);
				}
			}
			System.out.println();
		}
	}
	
	public static int buildMap(String paths, int currLet, int x, int y) {
		
		while(currLet < paths.length()) {
			System.out.println(x + " " + y + " " + currLet + " " + paths.charAt(currLet));
			char letter = paths.charAt(currLet);
			if(letter == 'N') {
				map[y-1][x] = '-';
				y -= 2;
				if(y < minY) minY = y;
			} else if(letter == 'S') {
				map[y+1][x] = '-';
				y += 2;
				if(y > maxY) maxY = y;
			} else if(letter == 'E') {
				map[y][x+1] = '|';
				x += 2;
				if(x > maxX) maxX = x;
			} else if(letter == 'W') {
				map[y][x-1] = '|';
				x -= 2;
				if(x < minX) minX = x;
			} else if(letter == '(') {
				System.out.println("branch " + (currLet+1));
				int newCurrLet = buildMap(paths, currLet+1, x, y);
				System.out.println("returned " + newCurrLet);
				while(paths.charAt(newCurrLet-1) == '|') {
					System.out.println("branch " + newCurrLet);
					newCurrLet = buildMap(paths, newCurrLet, x, y);
					System.out.println("returned " + newCurrLet);
				}
				currLet = newCurrLet;
			} else if(letter == ')') {
				return currLet+1;
			} else if(letter == '|') {
				/*int recurCurrLet = currLet+1;
				int left = 0;
				while(left >= 0) {
					if(paths.charAt(recurCurrLet) == '(') {
						++left;
					} else if(paths.charAt(recurCurrLet) == ')') {
						--left;
					}
					++recurCurrLet;
				}
				
				currLet = recurCurrLet-1;*/
				return currLet+1;
			}
			
			++currLet;
		}
		return paths.length();
		
	}
	
	/*public static void moveN(int x, int y) {
		//System.out.println("moveN " + x + " " + y);
		map.get(y-1).set(x, '-');
		if(y == 1) {
			List<Character> row = new ArrayList<>();
			for(int i = 0; i < map.get(0).size()/2; ++i) {
				row.add('#');
				row.add('.');
			}
			row.add('#');
			map.add(0, row);
			
			row = new ArrayList<>();
			for(int i = 0; i < map.get(0).size(); ++i) {
				row.add('#');
			}
			map.add(0, row);
			startY += 2;
		}
	}
	
	public static void moveS(int x, int y) {
		map.get(y+1).set(x, '-');
		if(y == map.size()-2) {
			List<Character> row = new ArrayList<>();
			for(int i = 0; i < map.get(0).size()/2; ++i) {
				row.add('#');
				row.add('.');
			}
			row.add('#');
			map.add(row);
			
			row = new ArrayList<>();
			for(int i = 0; i < map.get(0).size(); ++i) {
				row.add('#');
			}
			map.add(row);
		}
	}
	
	public static void moveE(int x, int y) {
		map.get(y).set(x+1, '|');
		if(x == map.get(0).size()-2) {
			for(int i = 0; i < map.size(); i+=2) {
				map.get(i).add('#');
				map.get(i).add('#');
			}
			for(int i = 1; i < map.size(); i+=2) {
				map.get(i).add('.');
				map.get(i).add('#');
			}
		}
	}
	
	public static void moveW(int x, int y) {
		map.get(y).set(x-1, '|');
		if(x == 1) {
			for(int i = 0; i < map.size(); i+=2) {
				map.get(i).add(0, '#');
				map.get(i).add(0, '#');
			}
			for(int i = 1; i < map.size(); i+=2) {
				map.get(i).add(0, '.');
				map.get(i).add(0, '#');
			}
			
			startX += 2;
		}
	}*/
}