import java.util.*;

public class A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String str1 = in.next();
		String str2 = in.next();
		
		int diff = str1.compareToIgnoreCase(str2);
		if(diff < 0) {
			diff = -1;
		} else if (diff > 0) {
			diff = 1;
		}
		
		System.out.println(diff);
	}
}