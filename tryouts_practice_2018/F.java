import java.util.*;

public class F {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		while(in.hasNext()) {
			int n = in.nextInt();
			
			Set<Integer> set = new HashSet<Integer>();
			int num1 = in.nextInt();
			boolean jolly = true;
			for(int i = 0; i < n-1; ++i) {
				int num2 = in.nextInt();
				int diff = Math.abs(num1-num2);
				//System.out.println(num1 + " " + num2 + " " + diff);
				//System.out.println(set);
				if(diff >= n || diff == 0 || set.contains(diff)) {
					jolly = false;
					in.nextLine();
					break;
				} else {
					set.add(diff);
					num1 = num2;
				}
			}
			
			System.out.println( (jolly ? "Jolly" : "Not jolly") );
		}
	}
}