import java.util.*;

public class P43 {
	public static void main(String[] args) {
		int depth = 7863;
		int targetX = 14;
		int targetY = 760;
		
		int[][] erosionLevels = new int[targetY+1][targetX+1];
		erosionLevels[0][0] = (0 + depth) % 20183;
		erosionLevels[targetY][targetX] = (0 + depth) % 20183;
		for(int x = 1; x <= targetX; ++x) {
			erosionLevels[0][x] = (x*16807 + depth) % 20183;
		}
		for(int y = 1; y <= targetY; ++y) {
			erosionLevels[y][0] = (y*48271 + depth) % 20183;
		}
		
		for(int y = 1; y <= targetY; ++y) {
			for(int x = 1; x <= targetX; ++x) {
				if(y == targetY && x == targetX) break; 
				erosionLevels[y][x] = (erosionLevels[y-1][x] * erosionLevels[y][x-1] + depth) % 20183;
			}
		}
		
		int risk = 0;
		for(int y = 0; y <= targetY; ++y) {
			for(int x = 0; x <= targetX; ++x) {
				risk += erosionLevels[y][x] % 3;
				if(erosionLevels[y][x] % 3 == 0) {
					System.out.print(".");
				} else if(erosionLevels[y][x] % 3 == 1) {
					System.out.print("=");
				} else {
					System.out.print("|");
				}
			}
			System.out.println();
		}
		
		System.out.println(risk);
	}
}