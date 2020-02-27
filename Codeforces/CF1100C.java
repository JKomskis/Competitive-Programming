import java.util.*;

public class CF1100C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int r = in.nextInt();
		
		double A = (n-2)*Math.PI/(n*2);
		double B = 2*Math.PI/n;
		
		// sinA/sinB = r+R / 2R
		// (sinA/sinB)*2R - R = r
		// R(2sinA/sinB - 1) = r
		// R = r / (2sinA/sinB - 1)
		double R = r / (2*Math.sin(A)/Math.sin(B) - 1);
		System.out.println(R);
	}
}