import java.util.*;
import java.awt.point;

public class yikes {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases-- > 0) {
			double M = in.nextDouble();
			double B = in.nextDouble();
			double D = in.nextDouble();
			double T = in.nextDouble();
			
			Dog max = new Dog(M);
			D -= T*B - (5/M)*B;
			
			}
		}
	}
}

class Bike {
	public Point p0, p1, v;
	
	public Bike(int x0, int x1, int v) {
		p0 = new Point(-x0, 5);
		p1 = new Point(-x1, 5);
		this.v = new Point(v, 0);
	}
}

class Dog {
	public Point p, v;
	
	public Dog(int v) {
		p = new Point(0, 5);
		v = new Point(0, v);
	}
}