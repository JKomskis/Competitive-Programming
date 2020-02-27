import java.util.*;

public class H {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int rows = in.nextInt();
		String[] busConfig = new String[rows];
		for(int i = 0; i < rows; ++i) {
			busConfig[i] = in.next();
		}
		
		boolean possible = false;
		for(int i = 0; i < rows; ++i) {
			if(busConfig[i].indexOf("OO") != -1) {
				possible = true;
				busConfig[i] = busConfig[i].replaceFirst("OO", "++");
				break;
			}
		}
		
		if(possible) {
			System.out.println("YES");
			for(int i = 0; i < rows; ++i) {
				System.out.println(busConfig[i]);
			}
		} else {
			System.out.println("NO");
		}
	}
}