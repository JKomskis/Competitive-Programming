import java.util.*;

public class oddities {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases-- > 0) {
			int n = in.nextInt();
			if((n & 1) == 0) { 
				System.out.println(n + " is even");
			} else {
				System.out.println(n + " is odd");
			}
		}
	}
}