import java.util.*;

public class register {
	public static void main(String[] args) {
		int[] primes = {2, 3, 5, 7, 11, 13, 17, 19};
		int[] weights = new int[8];
		weights[0] = 1;
		for(int i = 1; i < 8; ++i) {
			weights[i] = weights[i-1] * primes[i-1];
		}
		
		Scanner in = new Scanner(System.in);

		int incLeft = weights[7] * primes[7] - 1;
		for(int i = 0; i < 8; ++i) {
			incLeft -= weights[i] * in.nextInt();
		}
		
		System.out.println(incLeft);
	}
}