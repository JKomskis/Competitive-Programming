import java.util.*;

public class C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String message = in.next();
		String hello = "hello";
		
		int currHelloChar = 0;
		for(int i = 0; i < message.length() && currHelloChar < hello.length(); ++i) {
			if(message.charAt(i) == hello.charAt(currHelloChar)) {
				++currHelloChar;
			}
		}
		
		System.out.println( (currHelloChar==hello.length()) ? "YES" : "NO" );
	}
}