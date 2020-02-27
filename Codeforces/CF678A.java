import java.util.*;

public class CF678A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int k = in.nextInt();
		
		int rem = n % k;
		int ans = n + (k-rem);
		System.out.println(ans);
	}
}