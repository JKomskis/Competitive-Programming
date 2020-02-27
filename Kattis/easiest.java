import java.util.*;

public class easiest {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int N = in.nextInt();
		while(N != 0) {
			int p = 11;
			int Nsum = digitsSum(N);
			while( digitsSum(p*N) != Nsum) {
				++p;
			}
			
			System.out.println(p);
			N = in.nextInt();
		}
	}
	
	public static int digitsSum(int num) {
		int sum = 0;
		while(num > 0) {
			sum += num%10;
			num /= 10;
		}
		return sum;
	}
}