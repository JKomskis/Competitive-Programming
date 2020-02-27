import java.util.*;

public class kleptography {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int m = in.nextInt();
		
		String lastN = in.next();
		char[] cipherText = in.next().toCharArray();
		char[] key = new char[m];
		char[] plaintext = new char[m];
		
		for(int i = 0; i < lastN.length(); ++i) {
			plaintext[m-n+i] = lastN.charAt(i);
		}
		for(int i = m-1; i >= n; --i) {
			key[i] = subtract(cipherText[i], plaintext[i]);
			plaintext[i-n] = key[i];
		}
		
		for(int i = 0; i < plaintext.length; ++i) {
			System.out.print(plaintext[i]);
		}
		System.out.println();
		
	}
	
	public static int val(char c) {
		return c-'a';
	}
	public static char cha(int v) {
		return (char)('a'+v);
	}
	
	public static char subtract(char c1, char c2) {
		int val = val(c1) - val(c2);
		if(val < 0) val += 26;
		return cha(val);
	}
}