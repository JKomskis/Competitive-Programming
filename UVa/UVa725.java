import java.util.*;

public class UVa725 {
	static ArrayList<ArrayList<Frac>> map;
	
	public static void main(String[] args) {
		map = new ArrayList<>(80);
		for(int i = 0; i < 80; ++i) {
			map.add(new ArrayList<Frac>());
		}
		precompute(0, 0, 0, 0);
		
		Scanner in = new Scanner(System.in);
		
		int input = in.nextInt();
		while(input != 0) {
			if(map.get(input).isEmpty()) {
				System.out.println("There are no solutions for " + input + ".");
			} else {
				for(Frac frac: map.get(input)){
					System.out.print(frac.num + " / ");
					
					if(frac.denom < 9999) System.out.print("0");
					System.out.println(frac.denom + " = " + input);
				}
			}
			
			input = in.nextInt();
			
			if(input != 0)
				System.out.println();
		}
	}
	
	public static void precompute(int num, int denom, int digit, int used) {
		if(digit == 10 && num >= 13458) {
			double quotient = (double)num / (double)denom;
			if((int)(quotient) == quotient) {
				map.get((int)quotient).add(new Frac(num, denom));
			}
		} else {
			for(int i = 0; i < 10; ++i) {
				if((used & (1<<i)) != 0) continue;
				
				if(digit < 5) {
					precompute(num + (int)(i * Math.pow(10, (4-digit))), denom, digit+1, used | (1<<i));
				} else {
					precompute(num, denom + (int)(i * Math.pow(10, (9-digit))), digit+1, used | (1<<i));
				}
			}
		}
	}
}

class Frac {
	public int num, denom;
	
	public Frac(int num, int denom) {
		this.num = num;
		this.denom = denom;
	}
}