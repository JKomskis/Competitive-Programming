import java.util.*;

public class UVa11503 {
	public static void main(String[] main) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases --> 0) {
			UnionFind uf = new UnionFind();
			
			int friendships = in.nextInt();
			while(friendships --> 0) {
				String person1 = in.next();
				String person2 = in.next();
				
				System.out.println(uf.union(person1, person2));
			}
		}
	}
}

class UnionFind {
	HashMap<String, String> idMap = new HashMap<>();
	HashMap<String, Integer> sizeMap = new HashMap<>();
	
	public UnionFind() {}
	
	public int union(String a, String b) {		
		String rootA = root(a);
		String rootB = root(b);
		
		if(rootA.equals(rootB)) return sizeMap.getOrDefault(rootA, 1);
		
		if(sizeMap.getOrDefault(rootA, 0) < sizeMap.getOrDefault(rootB, 0)) {
			idMap.put(rootA, rootB);
			sizeMap.put(rootB, sizeMap.getOrDefault(rootA, 1) + sizeMap.getOrDefault(rootB, 1));			
			return sizeMap.get(rootB);
		} else {
			idMap.put(rootB, rootA);
			sizeMap.put(rootA, sizeMap.getOrDefault(rootA, 1) + sizeMap.getOrDefault(rootB, 1));
			return sizeMap.get(rootA);
		}
	}
	
	public String root(String s) {
		while( !s.equals(idMap.getOrDefault(s, s)) ) {
			idMap.put(s, idMap.getOrDefault(idMap.getOrDefault(s, s), idMap.getOrDefault(s, s)));
			s = idMap.getOrDefault(s, s);
		}
		
		return s;
	}
}