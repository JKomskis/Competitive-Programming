import java.util.*;

public class P28 {
	public static void main(String[] args) {
		int[] input = {1,6,5,0,6,1};
		
		List<Integer> scoreboard = new ArrayList<>();
		scoreboard.add(3);
		scoreboard.add(7);
		
		int curr1 = 0;
		int curr2 = 1;
		int idx = -1;
		while(true) {
			/*if(scoreboard.size() < 20) {
				System.out.println(scoreboard);
				System.out.println(curr1 + " " + curr2);
			}*/
			int sum = scoreboard.get(curr1) + scoreboard.get(curr2);
			if(sum >= 10)
				scoreboard.add(1);
			scoreboard.add(sum%10);
			
			curr1 = (curr1 + scoreboard.get(curr1) + 1) % scoreboard.size();
			curr2 = (curr2 + scoreboard.get(curr2) + 1) % scoreboard.size();
			//System.out.println(curr1 + " " + curr2);
			
			if(scoreboard.size() < input.length+2) continue;
			
			boolean found = true;
			for(int i = 0, j = scoreboard.size()-1-input.length; i < input.length; ++i, ++j) {
				//System.out.println(input[i] + " " + scoreboard.get(j));
				if(input[i] != scoreboard.get(j)) {
					found = false;
					break;
				}
			}
			if(found) {
				idx = scoreboard.size()-1-input.length;
				break;
			}
			
			if(sum < 10) continue;
			
			found = true;
			for(int i = 0, j = scoreboard.size()-1-input.length-1; i < input.length; ++i, ++j) {
				//System.out.println(input[i] + " " + scoreboard.get(j));
				if(input[i] != scoreboard.get(j)) {
					found = false;
					break;
				}
			}
			if(found) {
				idx = scoreboard.size()-1-input.length-1;
				break;
			}
		}
		
		//System.out.println(scoreboard);
		/*for(int i = input; i <= input+10; ++i) {
			System.out.print(scoreboard.get(i));
		}*/
		System.out.println(idx);
	}
}