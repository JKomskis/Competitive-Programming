import java.util.*;
import java.math.BigInteger;
import java.io.*;
import java.lang.*;

public class inversefactorial {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		precompute();
		/*BigInteger input = new BigInteger(in.next());
		BigInteger divisor = new BigInteger("2");
		
		BigInteger[] dividend = input.divideAndRemainder(divisor);
		input = dividend[0];
		while(dividend[1] == BigInteger.ZERO) {
			divisor = divisor.add(BigInteger.ONE);
			dividend = input.divideAndRemainder(divisor);
			input = dividend[0];
			System.out.println(input);
			System.out.println(divisor);
		}
		System.out.println(input);
		System.out.println(divisor);*/
	}
	
	public static void precompute() {
		PrintWriter pw = new PrintWriter(System.out);
		BigInteger num = BigInteger.ONE;
		BigInteger multiplier = BigInteger.ONE;
		
		while(num.toString().length() <= 1000000) {
			pw.println(num);
			
			num = num.multiply(multiplier);
			multiplier = multiplier.add(BigInteger.ONE);
		}		
	}
}