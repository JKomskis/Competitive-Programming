import java.util.*;

public class CF357B {
	public static List<Dance> dances;
	public static int[] colors;
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int m = in.nextInt();
		
		int[] colors = new int[n+1];
		for(int i = 0; i < m; ++i) {
			int first = in.nextInt();
			int second = in.nextInt();
			int third = in.nextInt();
			
			if(colors[first] == 0 && colors[second] == 0 && colors[third] == 0) {
				colors[first] = 1;
				colors[second] = 2;
				colors[third] = 3;
			} else if(colors[first] != 0) {
				if(colors[first] == 1) {
					colors[second] = 2;
					colors[third] = 3;
				} else if(colors[first] == 2) {
					colors[second] = 1;
					colors[third] = 3;
				} else if(colors[first] == 3) {
					colors[second] = 1;
					colors[third] = 2;
				}
			} else if(colors[second] != 0) {
				if(colors[second] == 1) {
					colors[first] = 2;
					colors[third] = 3;
				} else if(colors[second] == 2) {
					colors[first] = 1;
					colors[third] = 3;
				} else if(colors[second] == 3) {
					colors[first] = 1;
					colors[third] = 2;
				}
			} else if(colors[third] != 0) {
				if(colors[third] == 1) {
					colors[first] = 2;
					colors[second] = 3;
				} else if(colors[third] == 2) {
					colors[first] = 1;
					colors[second] = 3;
				} else if(colors[third] == 3) {
					colors[first] = 1;
					colors[second] = 2;
				}
			}
		}
		
		for(int i = 1; i <= n; ++i) {
			System.out.print(colors[i] + " ");
		}
		System.out.println();
		
	}
}

class Dance {
	public int first, second, third;
	public Dance(int f, int s, int t) {
		first = f;
		second = s;
		third = t;
	}
}