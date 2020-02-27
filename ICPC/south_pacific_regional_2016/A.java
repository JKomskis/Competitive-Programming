import java.util.*;

public class A{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int a = in.nextInt();
		int b = in.nextInt();
		/*for(int i = 1; i < 30; ++i){
			Point p = getLoc(i);
			System.out.println("i: " + i + " " + p.x + " " + p.y);
		}*/
		Point p1 = getLoc(a);
		Point p2 = getLoc(b);
		System.out.println(Math.abs(p1.x-p2.x) + Math.abs(p1.y-p2.y));
		
	}
	
	public static Point getLoc(int location){
		int s = (int)Math.floor((double)Math.sqrt((double)location));
		Point p = new Point();
		if((s&1) == 1){
			p.x = p.y = -(s-1)/2;
			int n = location - (s*s);
			if(n == 0){
				return p;
			}
			p.y--;
			n--;
			if(n == 0){
				return p;
			} else if(n < s+1){
				p.x = p.x+n;
				return p;
			} else {
				p.x = p.x+s;
				p.y = p.y + (n-s);
				return p;
			}
		}
		p.x = s/2;
		p.y = p.x-1;
		int n = location - (s*s);
		if(n == 0){
				return p;
		}
		p.y++;
		n--;
		if(n == 0){
			return p;
		} else if(n < s+1){
			p.x = p.x-n;
			return p;
		} else {
			p.x = p.x-s;
			p.y = p.y - (n-s);
			return p;
		}
	}
}

class Point{
	public int x;
	public int y;
}