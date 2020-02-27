import java.util.*;

public class G {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int set = 1;
		int n;
		while( (n = in.nextInt()) != 0) {
			int[] nums = new int[n];
			int totalBlocks = 0;
			
			for(int i = 0; i < n; ++i) {
				int curr = in.nextInt();
				totalBlocks += curr;
				nums[i] = curr;
			}
			
			int height = totalBlocks/n;
			int blocksToMove = 0;
			for(int i = 0; i < n; ++i) {
				if(nums[i] > height) {
					blocksToMove += nums[i] - height;
				}
			}
			
			System.out.println("Set #" + set);
			System.out.println("The minimum number of moves is " + blocksToMove + ".\n");
			++set;
		}
	}
}