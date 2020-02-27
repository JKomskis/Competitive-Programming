import java.util.*;

public class CF1106C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		long[] arr = new long[n];
		for(int i = 0; i < n; ++i) {
			arr[i] = in.nextInt();
		}
		Arrays.sort(arr);
		
		long sum = 0;
		for(int i = 0; i < n/2; ++i) {
			sum += Math.pow(arr[i]+arr[n-1-i], 2);
		}
		
		System.out.println(sum);
	}
}