import java.util.*;

public class CF538B {
	public static ArrayList<Integer> quasi;
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int[] digits = new int[7];
		
		for(int i = 6; i >= 0; --i) {
			digits[i] = n % 10;
			n /= 10;
		}
		
		ArrayList<Integer> components = new ArrayList<>();
		boolean done = true;
		for(int i = 0; i < 7; ++i) {
			done &= (digits[i] == 0);
		}
		while(!done) {
			/*for(int i = 0; i < 7; ++i) {
			System.out.print(digits[i] + " ");
			}
			System.out.println();*/
			int newNum = 0;
			for(int i = 0; i < 7; ++i) {
				if(digits[i] > 0) {
					--digits[i];
					newNum += 1;
				}
				newNum *= 10;
			}
			newNum /= 10;
			components.add(newNum);
		
			done = true;
			for(int i = 0; i < 7; ++i) {
				done &= (digits[i] == 0);
			}
		}
		
		System.out.println(components.size());
		for(Integer i: components) {
			System.out.print(i + " ");
		}
	}
}