import java.util.*;

public class F {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int[] nums = new int[n];
		long[] prefixSum = new long[n];
		nums[0] = in.nextInt();
		prefixSum[0] = nums[0];
		for(int i = 1; i < n; ++i) {
			nums[i] = in.nextInt();
			prefixSum[i] = prefixSum[i-1] + nums[i];
		}
		
		long max = 0;
		for(int i = 0; i < n; ++i) {
			if(prefixSum[i] == prefixSum[n-1]-prefixSum[i]) {
				max = Math.max(max, prefixSum[i]);
			}
		}
		//System.out.println(max);
		if(max > 0) {
			System.out.println(max);
			return;
		}
		
		max = 0;
		int leftBound = 1;
		int rightBound = n-2;
		while(leftBound >= 0 && leftBound <= n-1 && rightBound >= 0 && rightBound <= n-1 && leftBound <= rightBound) {			
			long leftSum = prefixSum[leftBound-1];
			long rightSum = prefixSum[n-1] - prefixSum[rightBound];
			//System.out.println(leftBound + " " + leftSum + " " + rightBound + " " + rightSum);
			while(leftBound <= rightBound && leftSum != rightSum) {
				if(leftSum < rightSum) {
					++leftBound;
					leftSum = prefixSum[leftBound-1];
				} else {
					--rightBound;
					rightSum = prefixSum[n-1] - prefixSum[rightBound];
				}
			}
			if(leftBound <= rightBound) {
				max = leftSum;
			}
			
			++leftBound;
			--rightBound;
		}
		
		System.out.println(max);
	}
}