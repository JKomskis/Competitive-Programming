import java.util.*;

public class inflation {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		List<Integer> nums = new ArrayList<>();
		for(int i = 0; i < n; ++i) {
			nums.add(in.nextInt());
		}
		Collections.sort(nums, Collections.reverseOrder());
		
		int currSize = n;
		double minFilled = 1;
		for(int i = 0; i < nums.size(); ++i) {
			if(currSize < nums.get(i)) {
				System.out.println("impossible");
				return;
			} else {
				double filled = (double)(nums.get(i))/currSize;
				minFilled = Math.min(minFilled, filled);
			}
			--currSize;
		}
		System.out.println(minFilled);
	}
}