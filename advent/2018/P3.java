import java.util.*;

public class P3 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int num2s = 0;
		int num3s = 0;
		
		while(in.hasNext()) {
			String id = in.next();
			int[] freqs = new int[26];
			for(char c: id.toCharArray()) {
				++freqs[c-'a'];
			}
			int has2 = 0;
			int has3 = 0;
			for(int i = 0; i < 26; ++i) {
				if(freqs[i] == 2) {
					has2 = 1;
				} else if(freqs[i] == 3) {
					has3 = 1;
				}
			}
			num2s += has2;
			num3s += has3;
		}
		
		System.out.println(num2s * num3s);
	}
}