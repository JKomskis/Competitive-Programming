import java.util.*;

public class CF678C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		long n = in.nextInt();
		long a = in.nextInt();
		long b = in.nextInt();
		long p = in.nextInt();
		long q = in.nextInt();
		
		long ans = (n/a)*p + (n/b)*q - (n/lcm(a, b))*Math.min(p, q);
		System.out.println(ans);
		
	}
	
	public static long gcd(long a, long b){        
		if(b==0)
			return a;
		return gcd(b,a%b);
	}

	public static long lcm(long a, long b){     
		if(a>b)
			return (a/gcd(a,b))*b;
		else
			return (b/gcd(a,b))*a;    
	} 
}