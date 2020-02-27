import java.util.*;

public class P2 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		HashSet<Integer> set = new HashSet<>();
		int freq = 0;
		ArrayList<Integer> nums = new ArrayList<>();
		while(in.hasNext()) {
			nums.add(in.nextInt());
		}
		int curr = 0;
		while(!set.contains(freq)) {
			//System.out.println(freq);
			set.add(freq);
			freq += nums.get(curr);
			curr = (curr+1)%nums.size();
		}
		System.out.println(freq);
	}

}