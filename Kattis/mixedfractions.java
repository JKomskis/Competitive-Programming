import java.util.*;

public class mixedfractions {
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		
		int numerator = in.nextInt();
		int denominator = in.nextInt();		
		while(!(numerator == 0 && denominator == 0)) {
			System.out.println(numerator/denominator + " " + numerator%denominator + " / " + denominator);
			
			numerator = in.nextInt();
			denominator = in.nextInt();
		}
	}
}