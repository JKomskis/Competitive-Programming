import java.util.*;

public class CF670A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		
		int weeks = (n/7);
		int leftover = n%7;
		
		int min = weeks*2;
		if(leftover == 6) {
			min += 1;
		}
		
		int max = weeks*2;
		max += Math.min(leftover, 2);
		
		System.out.println(min + " " + max);
	}
}