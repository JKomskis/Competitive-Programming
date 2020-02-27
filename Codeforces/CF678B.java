import java.util.*;

public class CF678B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int year = in.nextInt();
		
		int startDay = isLeapYear(year) ? 2 : 1;
		int currYear = year+1;
		while(startDay != 0 || isLeapYear(year) != isLeapYear(currYear)) {
			startDay += isLeapYear(currYear) ? 2 : 1;
			startDay %= 7;
			++currYear;
		}
		System.out.println(currYear - startDay);
		
	}
	
	public static boolean isLeapYear(int year) {
		if(year % 400 == 0) return true;
		if(year % 100 == 0) return false;
		if(year % 4 == 0) return true;
		return false;
	}
}