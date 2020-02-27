import java.util.*;

public class P9 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		String alpha = "abcdefghijklmnopqrstuvwxyz";
		String polymer = in.next();
		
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
		
		System.out.println(polymer.length());
	}
}