import java.util.*;

public class marswindow {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int year = in.nextInt();
		int months = (year-2018) * 12;
		
		if(months % 26 >= 18 || months % 26 <= 2) {
			System.out.println("yes");
		} else {
			System.out.println("no");
		}
	}
}