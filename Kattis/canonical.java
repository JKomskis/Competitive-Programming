import java.util.*;

public class canonical {
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		
		int numDenom = in.nextInt();
		int[] denoms = new int[numDenom];
		for(int i = 0; i < numDenom; ++i) {
			denoms[i] = in.nextInt();
		}
		
		int[] dp = new int[denoms[numDenom-2] + denoms[numDenom-1]];
		Arrays.fill(dp, Integer.MAX_VALUE);
		int[] greedy = new int[denoms[numDenom-2] + denoms[numDenom-1]];
		Arrays.fill(greedy, Integer.MAX_VALUE);
		
		for(int i = 0; i < numDenom; ++i) {
			dp[denoms[i]] = 1;
			greedy[denoms[i]] = 1;
		}
		
		for(int i = 0; i < dp.length; ++i) {
			if(dp[i] == 1) continue;
			
			for(int currDenom = 0; currDenom < numDenom; ++currDenom) {
				if(i - denoms[currDenom] < 0) continue;
				
				dp[i] = Math.min(dp[i], dp[i-denoms[currDenom]] + 1);
			}
			
			for(int currDenom = numDenom-1; currDenom >= 0; --currDenom) {
				if(i - denoms[currDenom] < 0) continue;
				
				greedy[i] = dp[i-denoms[currDenom]] + 1;
				break;
			}
			
			if(greedy[i] > dp[i]) {
				System.out.println("non-canonical");
				return;
			}
			
			
		}
		
		System.out.println("canonical");
		
		/*for(int i = 0; i < dp.length; ++i) {
			System.out.print(dp[i] + " ");
		}
		System.out.println();
		
		for(int i = 0; i < dp.length; ++i) {
			System.out.print(greedy[i] + " ");
		}
		System.out.println();*/
	}
}