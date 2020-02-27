import java.util.*;
import java.lang.Math;

public class suspensionbridges {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		double d = in.nextDouble();
		double s = in.nextDouble();
		
		double lo = 0;
		double hi = 126000;
		double mid = 0;
		double midValue = Double.MAX_VALUE;
		
		while (mid >= 0 && Math.abs(midValue-s) > .00000000001) {
		//while(midValue != s){
			mid = lo + (hi-lo)/2;
			//System.out.print("lo: " + lo + " hi: " + hi + " ");
			//System.out.print(mid + " ");
			
			midValue = Math.pow(Math.E, (d/2/mid)) + Math.pow(Math.E, (-d/2/mid));
			midValue *= mid;
			midValue /= 2;
			midValue -= mid;
			
			//System.out.println(midValue);
			
			if(midValue < s) {
				hi = mid;
			} else {
				lo  = mid;
			}
		}
		//System.out.println(mid + " " + s);
		
		double length = Math.pow(Math.E, (d/2/mid)) - Math.pow(Math.E, (-d/2/mid));
		length *= mid;
		System.out.println(length);
	}
}