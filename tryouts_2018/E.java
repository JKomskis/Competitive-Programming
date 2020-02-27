import java.util.*;

public class E {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int turns = in.nextInt();
		String kuro = in.next();
		String shiro = in.next();
		String katie = in.next();
		
		int kuroMax = 0;
		int shiroMax = 0;
		int katieMax = 0;
		
		HashMap<Character, Integer> charFreq = new HashMap<>();
		for(int i = 0; i < kuro.length(); ++i) {
			char curr = kuro.charAt(i);
			if(!charFreq.containsKey(curr)) {
				charFreq.put(curr, 1);
			} else {
				charFreq.put(curr, charFreq.get(curr)+1); 
			}
			kuroMax = Math.max(kuroMax, charFreq.get(curr));
		}
		
		charFreq = new HashMap<>();
		for(int i = 0; i < shiro.length(); ++i) {
			char curr = shiro.charAt(i);
			if(!charFreq.containsKey(curr)) {
				charFreq.put(curr, 1);
			} else {
				charFreq.put(curr, charFreq.get(curr)+1); 
			}
			shiroMax = Math.max(shiroMax, charFreq.get(curr));
		}
		
		charFreq = new HashMap<>();
		for(int i = 0; i < katie.length(); ++i) {
			char curr = katie.charAt(i);
			if(!charFreq.containsKey(curr)) {
				charFreq.put(curr, 1);
			} else {
				charFreq.put(curr, charFreq.get(curr)+1); 
			}
			katieMax = Math.max(katieMax, charFreq.get(curr));
		}
		
		int kuroScore = 0;
		int shiroScore = 0;
		int katieScore = 0;
		if(kuroMax != kuro.length() || turns != 1){
			kuroScore = Math.min(kuroMax + turns, kuro.length());
		} else {
			kuroScore = kuroMax - 1;
		}
		if(shiroMax != shiro.length() || turns != 1){
			shiroScore = Math.min(shiroMax + turns, shiro.length());
		} else {
			shiroScore = shiroMax - 1;
		}
		if(katieMax != katie.length() || turns != 1){
			katieScore = Math.min(katieMax + turns, katie.length());
		} else {
			katieScore = katieMax - 1;
		}
		
		//System.out.println(kuroScore + " " + shiroScore + " " + katieScore);

		if(kuroScore > shiroScore && kuroScore > katieScore) {
			System.out.println("Kuro");
		} else if (shiroScore > kuroScore && shiroScore > katieScore) {
			System.out.println("Shiro");
		} else if (katieScore > kuroScore && katieScore > shiroScore) {
			System.out.println("Katie");
		} else {
			System.out.println("Draw");
		}
	}
}