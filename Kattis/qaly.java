import java.util.*;

public class qaly {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int N = in.nextInt();
		double qual = 0;
		while(N --> 0) {
			qual += in.nextDouble() * in.nextDouble();
		}
		
		System.out.println(qual);
	}
}