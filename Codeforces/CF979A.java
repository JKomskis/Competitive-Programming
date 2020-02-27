import java.util.*;

public class CF979A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		long numFriends = in.nextLong();
		
		long totalPeople = numFriends + 1;
		
		if(totalPeople == 1) {
			System.out.println("0");
		} else if( (totalPeople & 1) == 0 ) {
			System.out.println(totalPeople / 2);
		} else {
			System.out.println(totalPeople);
		}
	}
}

/*
1 -> 0
2 -> 1
3 -> 3
4 -> 2
5 -> 5
6 -> 3
7 -> 7
8 -> 4
*/