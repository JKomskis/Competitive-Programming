import java.util.*;

public class PALIN {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases --> 0) {
			StringBuilder number = new StringBuilder();
			number.append(in.next());
			boolean isLarger = false;
			
			for(int i = 0; i <= (number.length()-1)/2; ++i) {
				int n1 = Character.getNumericValue(number.charAt(i));
				int n2 = Character.getNumericValue(number.charAt(number.length()-1-i));
				
				if(n1 > n2) {
					isLarger = true;
				} else if (n1 < n2) {
					isLarger = false;
				}
				
				int toSet = n1;
				if(i == (number.length()-1)/2 && !isLarger) {
					++toSet;
					
					//edge case to handle numbers like 9 and 2993
					if(n1 == 9 && n2 == 9) {
						while(i >= 0 && number.charAt(i) == '9') {
							number.setCharAt(i, '0');
							number.setCharAt(number.length()-1-i, '0');
							
							--i;
						}
						
						if(i < 0) {
							number.setCharAt(0, '1');
							number.append('1');
						} else {
							toSet = Character.getNumericValue(number.charAt(i));
							++toSet;
							number.setCharAt(i, (char)(toSet + '0'));
							number.setCharAt(number.length()-1-i, (char)(toSet + '0'));
						}
						
						break;
					}
				}
				
				number.setCharAt(i, (char)(toSet + '0'));
				number.setCharAt(number.length()-1-i, (char)(toSet + '0'));
			}
			
			System.out.println(number.toString());
		}
	}
}


/*
808 -> 818
2113 -> 2222

2111 -> 2112
2121 -> 2222

2983 -> 2992

10 -> 11
20 -> 22
1200 -> 1221
30 -> 33

11 -> 22
12 -> 22
13 -> 22
14 -> 22
15 -> 22

50 -> 55
51 -> 55
52 -> 55
53 -> 55
54 -> 55
55 -> 66
56 -> 66
57 -> 66
58 -> 66
59 -> 66

1991 -> 2002
*/