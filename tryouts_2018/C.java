import java.util.*;

public class C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int chairs = in.nextInt();
		String seating = in.next();
		
		if(chairs == 1) {
			System.out.println( (seating.charAt(0)=='0')?"No":"Yes" );
			return;
		}
		
		if(seating.charAt(0) == '0' && seating.charAt(1) == '0') {
			System.out.println("No");
			return;
		}
		
		if(seating.charAt(chairs-1) == '0' && seating.charAt(chairs-2) == '0') {
			System.out.println("No");
			return;
		}
		
		for(int i = 0; i < chairs-1; ++i) {
			if(seating.charAt(i) == '1' && seating.charAt(i+1) == '1') {
				System.out.println("No");
				return;
			}
		}
		
		if(seating.indexOf("000") != -1) {
			System.out.println("No");
		} else {
			System.out.println("Yes");
		}
		
		
	}
}