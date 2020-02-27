import java.util.*;

public class P27 {
	public static void main(String[] args) {
		int input = 165061;
		
		List<Integer> scoreboard = new ArrayList<>();
		scoreboard.add(3);
		scoreboard.add(7);
		
		int curr1 = 0;
		int curr2 = 1;
		while(scoreboard.size() <= input+10 ) {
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
		}
		
		//System.out.println(scoreboard);
		for(int i = input; i < input+10; ++i) {
			System.out.print(scoreboard.get(i));
		}
	}
}