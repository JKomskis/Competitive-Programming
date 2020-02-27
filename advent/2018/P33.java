import java.util.*;
import java.awt.Point;

public class P33 {
	static char[][] map;
	static int minX, maxX, minY, maxY;
	static int reachable = 0;
	public static void main(String args[]) {
		Scanner in = new Scanner(System.in);
		
		List<List<Integer>> ranges = new ArrayList<>();
		while(in.hasNext()) {
			List<Integer> range = new ArrayList<>();
			String word = in.next();
			int xStart = 0, xEnd = 0, yStart = 0, yEnd = 0;
			int num = Integer.parseInt(word.substring(2, word.length()-1));
			if(word.charAt(0) == 'x') {
				xStart = xEnd = num;
			} else {
				yStart = yEnd = num;
			}
			
			word = in.next();
			int startNum = Integer.parseInt(word.substring(2, word.indexOf("..")));
			int endNum = Integer.parseInt(word.substring(word.indexOf("..")+2));
			if(word.charAt(0) == 'x') {
				xStart = startNum;
				xEnd = endNum;
			} else {
				yStart = startNum;
				yEnd = endNum;
			}
			
			range.add(xStart);
			range.add(xEnd);
			range.add(yStart);
			range.add(yEnd);
			ranges.add(range);
		}
		
		minX = minY = Integer.MAX_VALUE;
		maxX = maxY = Integer.MIN_VALUE;
		for(List<Integer> range: ranges) {
			if(range.get(0) < minX) {
				minX = range.get(0);
			}
			if(range.get(1) < minX) {
				minX = range.get(1);
			}
			if(range.get(0) > maxX) {
				maxX = range.get(0);
			}
			if(range.get(1) > maxX) {
				maxX = range.get(1);
			}
			if(range.get(2) < minY) {
				minY = range.get(2);
			}
			if(range.get(3) < minY) {
				minY = range.get(3);
			}
			if(range.get(2) > maxY) {
				maxY = range.get(2);
			}
			if(range.get(3) > maxY) {
				maxY = range.get(3);
			}
		}
		
		map = new char[maxY-minY+1][maxX-minX+1+4];
		for(int i = 0; i < map.length; ++i) {
			for(int j = 0; j < map[0].length; ++j) {
				map[i][j] = '.';
			}
		}
		
		for(List<Integer> range: ranges) {
			//System.out.println(minX + " " + maxX + " " + minY + " " + maxY);
			//System.out.println(range);
			for(int x = range.get(0); x <= range.get(1); ++x) {
				for(int y = range.get(2); y <= range.get(3); ++y) {
					map[y-minY][x-minX+2] = '#';
				}
			}
		}
		
		for(int y = 0; y < map.length; ++y) {
			for(int x = 0; x < map[0].length; ++x) {
				System.out.print(map[y][x]);
			}
			System.out.println();
		}
		System.out.println();
		
		expand(500-minX, 0);
		
		for(int y = 0; y < map.length; ++y) {
			for(int x = 0; x < map[0].length; ++x) {
				System.out.print(map[y][x]);
			}
			System.out.println();
		}
		System.out.println();
		
		for(int y = 0; y < map.length; ++y) {
			for(int x = 0; x < map[0].length; ++x) {
				if(map[y][x] == '|' || map[y][x] == '~') {
					++reachable;
				}
			}
		}
		System.out.println(reachable);
	}
	
	public static void expand(int x, int y){
		if(y >= map.length) return;
		map[y][x] = '|';
		if(y >= map.length-1) return;
		
		if(y < map.length-1 && map[y+1][x] == '.') {
			expand(x, y+1);
		}

		//expand horizontally
		int currX = x-1;
		boolean leftSettle = true;
		while(currX >= 0 && map[y][currX] == '.' && (map[y+1][currX+1] == '#' || map[y+1][currX+1] == '~')) {
			if(map[y+1][currX] == '.') {
				expand(currX, y+1);
			}
			map[y][currX] = '|';
			--currX;
		}
		int leftBound = currX;
		if(map[y][currX] == '.') {
			leftSettle = false;
		}
		
		currX = x+1;
		boolean rightSettle = true;
		while(currX < map[0].length && map[y][currX] == '.' && (map[y+1][currX-1] == '#' || map[y+1][currX-1] == '~')) {
			if(map[y+1][currX] == '.') {
				expand(currX, y+1);
			}
			map[y][currX] = '|';
			++currX;
		}
		int rightBound = currX;
		if(map[y][currX] == '.') {
			rightSettle = false;
		}
		
		if(leftSettle && rightSettle) {
			for(int i = leftBound+1; i < rightBound; ++i) {
				map[y][i] = '~';
			}
		}
		
		/*for(int yy = 0; yy < map.length; ++yy) {
			for(int xx = 0; xx < map[0].length; ++xx) {
				System.out.print(map[yy][xx]);
			}
			System.out.println();
		}
		System.out.println();*/
		/*if(x <= 0 || map[y][x-1] == '#') {

		} else if(x > 0 
			&& (map[y+1][x] == '#' || map[y+1][x] == '~'))
			&& {
			
		}*/
	}
}