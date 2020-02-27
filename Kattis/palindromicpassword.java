import java.util.*;

public class palindromicpassword {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		ArrayList<Integer> palindromes = precompute();
		//System.out.println(palindromes);
		
		int n = in.nextInt();
		for(int i = 0; i < n; ++i) {
			int num = in.nextInt();
			
			int diff = Integer.MAX_VALUE;
			int min = -1;
			for(int j = 0; j < palindromes.size(); ++j) {
				if(Math.abs(num-palindromes.get(j)) < diff) {
					diff = Math.abs(num-palindromes.get(j));
					min = j;
				}
			}
			System.out.println(palindromes.get(min));
			
			/*int lo = 0;
			int hi = palindromes.size() - 1;
			int mid = 0;
			
			boolean done = false;
			while(lo < hi) {
				mid = lo + (hi-lo)/2;
				
				//System.out.println(palindromes.get(lo) + " " + palindromes.get(mid) + " " + palindromes.get(hi));
				
				if(num == palindromes.get(mid)) {
					System.out.println(num);
					done = true;
					break;
				} else if(num < palindromes.get(mid)) {
					hi = mid-1;
				} else {
					lo = mid+1;
				}
			}
			
			if(!done) {
				int diff = Math.abs(palindromes.get(mid) - num);
				int result = mid;
				System.out.println(palindromes.get(result) + " " + result);
				
				if(mid > 0 && Math.abs(palindromes.get(mid-1) - num) < diff) {
					diff = Math.abs(palindromes.get(mid-1));
					result = mid-1;
				}
				
				if(mid < palindromes.size()-1 && Math.abs(palindromes.get(mid+1) - num) < diff) {
					diff = Math.abs(palindromes.get(mid+1));
					result = mid+1;
				}
				
				System.out.println(palindromes.get(result));
			}*/
		}
	}
	
	public static ArrayList<Integer> precompute() {
		ArrayList<Integer> list = new ArrayList<>();
		for(int i = 100000; i < 1000000; ++i) {
			if(isPalindrome(i)) {
				list.add(i);
			}
		}
		return list;
	}
	
	public static boolean isPalindrome(int i) {
		int iCpy = i;
		int iRev = 0;
		while(iCpy > 0) {
			iRev += iCpy % 10;
			iCpy /= 10;
			iRev *= 10;
		}
		iRev /= 10;
		//System.out.println(i + " " + iRev);
		return (i - iRev) == 0;
	}

}