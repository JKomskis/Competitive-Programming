import java.util.*;

public class P35 {
	static int[] dx = {-1, 0, 1, -1, 1, -1, 0, 1};
	static int[] dy = {-1, -1, -1, 0, 0, 1, 1, 1};
	
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		char[][] map = new char[50][50];
		for(int y = 0; y < map.length; ++y) {
			map[y] = in.next().toCharArray();
		}
		
		HashMap<ArrayList<Character>, Integer> seen = new HashMap<>();
		
		for(int m = 1; m <= 496; ++m) {
			char[][] newMap = new char[map.length][map[0].length];
			for(int y = 0; y < map.length; ++y) {
				for(int x = 0; x < map[0].length; ++x) {
					if(map[y][x] == '.') {
						int num = getNum(map, x, y, '|');
						if(num >= 3) {
							newMap[y][x] = '|';
						} else {
							newMap[y][x] = '.';
						}
					} else if (map[y][x] == '|') {
						int num = getNum(map, x, y, '#');
						if(num >= 3) {
							newMap[y][x] = '#';
						} else {
							newMap[y][x] = '|';
						}
					} else {
						int numLum = getNum(map, x, y, '#');
						int numTree = getNum(map, x, y, '|');
						if(numLum >= 1 && numTree >= 1) {
							newMap[y][x] = '#';
						} else {
							newMap[y][x] = '.';
						}
					}
				}
			}
			map = newMap;
			ArrayList<Character> mapList = new ArrayList<>();
			for(int y = 0; y < map.length; ++y) {
				for(int x = 0; x < map[0].length; ++x) {
					System.out.print(map[y][x]);
					mapList.add(map[y][x]);
				}
				System.out.println();
			}
			System.out.println();
			
			if(seen.containsKey(mapList)) {
				System.out.println("Cycle " + seen.get(mapList) + "->" + m);
				return;
			} else {
				seen.put(mapList, m);
			}
		}
		
		int numTree = 0;
		int numLum = 0;
		for(int y = 0; y < map.length; ++y) {
			for(int x = 0; x < map[0].length; ++x) {
				if(map[y][x] == '#') {
					++numLum;
				} else if(map[y][x] == '|') {
					++numTree;
				}
			}
		}
		System.out.println(numTree + " " + numLum);
		System.out.println(numTree * numLum);
	}
	
	public static int getNum(char[][] map, int x, int y, char target) {
		int seen = 0;
		for(int p = 0; p < dx.length; ++p) {
			int xx = x + dx[p];
			int yy = y + dy[p];
			if(xx >= 0 && xx < map[0].length && yy >= 0 && yy < map.length
				&& map[yy][xx] == target) {
				++seen;
			}
		}
		return seen;
	}
}