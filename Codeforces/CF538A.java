import java.util.*;

public class CF538A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String input = in.next();
		String target = "CODEFORCES";
		if(input.length() <= target.length()) {
			System.out.println("NO");
		} else if(input.substring(0, target.length()).equals(target)) {
			System.out.println("YES");
		} else if(input.substring(input.length() - target.length()).equals(target)) {
			System.out.println("YES");
		} else {
			int start = 0;
			while(input.charAt(start) == target.charAt(start)) {
				++start;
			}
			int end = input.length()-1;
			int tarEnd = target.length() - 1;
			while(input.charAt(end) == target.charAt(tarEnd)) {
				--end;
				--tarEnd;
			}
			if(start + (input.length()-end)-1 >= target.length()) {
				System.out.println("YES");
			} else {
				System.out.println("NO");
			}
		}

	}
}

/*
import java.util.*;

public class CF538A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String input = in.next();
		for(int i = 0; i <= input.length(); ++i) {
			for(int j = i+1; j <= input.length(); ++j) {
				String left = input.substring(0, i) + input.substring(j);
				if(left.equals("CODEFORCES")) {
					System.out.println("YES");
					return;
				}
			}
		}
		System.out.println("NO");
	}
}

*/