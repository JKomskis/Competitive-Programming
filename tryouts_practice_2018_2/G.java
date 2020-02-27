import java.util.*;

public class G {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		int n = in.nextInt();
		
		int dec = 0;
		int power = 1;
		while(n > 0) {
			int lastDigit = n % 10;
			if(lastDigit == 7) {
				dec += Math.pow(2, power);
			}
			
			n /= 10;
			++power;
		}
		
		dec = dec / 2 + 1;
		
		int numDigits = power-1;
		
		int position = (int)(Math.pow(2, numDigits)) - 2 + dec;
		
		System.out.println(position);
		
	}
	
}

/*
4 => 1
7 => 2
77 => 6
*/