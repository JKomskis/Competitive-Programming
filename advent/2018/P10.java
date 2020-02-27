import java.util.*;

public class P10 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String alpha = "abcdefghijklmnopqrstuvwxyz";
		String polymer = in.next();
		
		int min = Integer.MAX_VALUE;
		for(int i = 0; i < alpha.length(); ++i) {
			String newPoly = new String(polymer);
			String unit = alpha.substring(i, i+1);
			while(newPoly.indexOf(unit) != -1) {
				newPoly = newPoly.substring(0, newPoly.indexOf(unit)) + newPoly.substring(newPoly.indexOf(unit)+1);
			}
			unit = unit.toUpperCase();
			while(newPoly.indexOf(unit) != -1) {
				newPoly = newPoly.substring(0, newPoly.indexOf(unit)) + newPoly.substring(newPoly.indexOf(unit)+1);
			}
			
			min = Math.min(min, collapse(newPoly));
		}
		
		System.out.println(min);
	}
	
	public static int collapse(String polymer) {
		String alpha = "abcdefghijklmnopqrstuvwxyz";
		boolean progress = true;
		while(progress) {
			progress = false;
			for(int i = 0; i < alpha.length(); ++i) {
				String opt1 = alpha.substring(i, i+1) + alpha.substring(i, i+1).toUpperCase();
				String opt2 = alpha.substring(i, i+1).toUpperCase() + alpha.substring(i, i+1);
				if(polymer.indexOf(opt1) != -1) {
					polymer = polymer.substring(0, polymer.indexOf(opt1)) + polymer.substring(polymer.indexOf(opt1)+2);
					progress = true;
				}
				if(polymer.indexOf(opt2) != -1) {
					polymer = polymer.substring(0, polymer.indexOf(opt2)) + polymer.substring(polymer.indexOf(opt2)+2);
					progress = true;
				}
			}
		}
		
		return polymer.length();
	}
}