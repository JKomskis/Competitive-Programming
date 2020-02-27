import java.util.*;

public class combinationlock {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int startPos = in.nextInt();
		int num1 = in.nextInt();
		int num2 = in.nextInt();
		int num3 = in.nextInt();
		
		while(!(startPos == 0 && num1 == 0 && num2 == 0 && num3 == 0)) {			
			int totalDegrees = 1080;
			totalDegrees += turnCW(startPos, num1);
			totalDegrees += turnCCW(num1, num2);
			totalDegrees += turnCW(num2, num3);
			
			System.out.println(totalDegrees);
			
			startPos = in.nextInt();
			num1 = in.nextInt();
			num2 = in.nextInt();
			num3 = in.nextInt();
		}
	}
	
	public static int turnCW(int from, int to) {
		int change = 0;
		if(from >= to) {
			change = from - to;
		} else {
			change = 40 + from - to;
		}
		
		return change * 9; //each number is a change of 9 degrees (360 / 40 = 9)
	}
	
	public static int turnCCW(int from, int to) {
		return turnCW(to, from);
	}
}