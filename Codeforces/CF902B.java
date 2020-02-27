import java.util.*;

public class CF902B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int[] parent = new int[n+1];
		int[] color = new int[n+1];
		
		for(int i = 2; i < parent.length; ++i) {
			parent[i] = in.nextInt();
		}
		for(int i = 1; i < color.length; ++i) {
			color[i] = in.nextInt();
		}
		
		int ans = 1;
		for(int i = 2; i < color.length; ++i) {
			if(color[parent[i]] != color[i]) {
				++ans;
			}
		}
		
		System.out.println(ans);
	}
}