import java.util.*;

public class CF1113B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int machines = in.nextInt();
		//int[] powers = new int[machines];
		int[] machinesPresent = new int[101];
		for(int i = 0; i < machines; ++i) {
			++machinesPresent[in.nextInt()];
		}
		
		int min = 0;
		for(int i = 1; i < 101; ++i) {
			if(machinesPresent[i] > 0) {
				min = i;
				break;
			}
		}
		
		int total = 0;
		for(int i = 1; i < 101; ++i) {
			total += i * machinesPresent[i];
		}
		
		int score = 0;
		for(int i = 0; i < 101; ++i) {
			if(machinesPresent[i] == 0) continue;
			if(i == min && machinesPresent[i] == 1) continue;
			
			int sqrt = (int)(Math.sqrt(i))+1;
			for(int d = 2; d <= sqrt; ++d) {
				if(i % d == 0) {
					int diff = (i - i/d) - (min*d - min);
					score = Math.max(score, diff);
				}
			}
		}
		
		System.out.println(total-score);
	}
}