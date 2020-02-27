import java.util.*;

public class J {
	public static Map<String, Map<String, Long>> memo;
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String s = in.next();
		String t = in.next();
		
		memo = new HashMap<>();
		System.out.println(solve(s, t, false));
	}
	
	public static long solve(String s, String t, boolean started) {
		System.out.println(s + " " + t);
		if(memo.containsKey(s) && memo.get(s).containsKey(t)) {
			return memo.get(s).get(t);
		}
		
		long ans = 0;
		if(t.isEmpty()) {
			ans = (1+s.length());
		} else if(s.isEmpty()) {
			return 0;
		} else {
			if(s.charAt(0) == t.charAt(0)) {
				ans += solve(s.substring(1), t.substring(1), true);
				if(!started) {
					ans += solve(s.substring(1), t, started|false);
				}
			} else {
				ans += solve(s.substring(1), t, started | false);
			}
			

		}
		
		if(!memo.containsKey(s)) {
			memo.put(s, new HashMap<>());
		}
		memo.get(s).put(t, ans);
		System.out.println(s + " " + t + " " + ans);
		return ans;
	}
}