import java.util.*;

public class ninepacks {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numHPacks = in.nextInt();
		int[] HPacks = new int[numHPacks];
		int totalH = 1;
		for(int i = 0; i < numHPacks; ++i) {
			HPacks[i] = in.nextInt();
			totalH += HPacks[i];
		}
		
		int numBPacks = in.nextInt();
		int[] BPacks = new int[numBPacks];
		int totalB = 1;
		for(int i = 0; i < numBPacks; ++i) {
			BPacks[i] = in.nextInt();
			totalB += BPacks[i];
		}
		
		if(numHPacks == 0 || numBPacks == 0) {
			System.out.println("impossible");
			return;
		}
		
		int[][] dpH = new int[numHPacks][totalH];
		//HashMap<Integer, Set<Integer>> occurences = new HashMap<>();
		HashMap<Integer, Integer> occurences = new HashMap<>();
		
		dpH[0][HPacks[0]] = 1;
		//occurences.put(1, new HashSet<>());
		//occurences.get(1).add(HPacks[0]);
		occurences.put(HPacks[0], 1);
		for(int p = 1; p < numHPacks; ++p) {
			dpH[p][HPacks[p]] = 1;
			occurences.put(HPacks[p], 1);
			for(int s = 0; s < totalH; ++s) {
				if(dpH[p-1][s] != 0) {
					if(dpH[p][s] == 0) dpH[p][s] = dpH[p-1][s];
					else dpH[p][s] = Math.min(dpH[p][s], dpH[p-1][s]);
				}
				if(s >= HPacks[p] && dpH[p-1][s-HPacks[p]] != 0) {
					if(dpH[p][s] == 0) dpH[p][s] = dpH[p-1][s-HPacks[p]] + 1;
					else dpH[p][s] = Math.min(dpH[p][s], dpH[p-1][s-HPacks[p]] + 1);
					/*Set<Integer> set = occurences.get(dpH[p][s]);
					if(set == null) {
						set = new HashSet<>();
						occurences.put(dpH[p][s], set);
					}
					set.add(s);*/
					Integer occurence = occurences.get(s);
					if(occurence == null || occurence > dpH[p][s]) {
						occurences.put(s, dpH[p][s]);
					}
				}
			}
		}
		
		/*for(int p = 0; p < numHPacks; ++p) {
			for(int s = 0; s < totalH; ++s) {
				System.out.print(dpH[p][s] + " ");
			}
			System.out.println();
		}*/
		//System.out.println(occurences);
		
		int minPacks = Integer.MAX_VALUE;
		int[][] dpB = new int[numBPacks][totalB];
		
		dpB[0][BPacks[0]] = 1;
		if(occurences.containsKey(BPacks[0])) {
			minPacks = Math.min(minPacks, 1 + occurences.get(BPacks[0]));
		}
		for(int p = 1; p < numBPacks; ++p) {
			dpB[p][BPacks[p]] = 1;
			if(occurences.containsKey(BPacks[p])) {
				minPacks = Math.min(minPacks, 1 + occurences.get(BPacks[p]));
			}
			for(int s = 0; s < totalB; ++s) {
				if(dpB[p-1][s] != 0) {
					if(dpB[p][s] == 0) dpB[p][s] = dpB[p-1][s];
					else dpB[p][s] = Math.min(dpB[p][s], dpB[p-1][s]);
				}
				if(s >= BPacks[p] && dpB[p-1][s-BPacks[p]] != 0) {
					if(dpB[p][s] == 0) dpB[p][s] = dpB[p-1][s-BPacks[p]] + 1;
					else dpB[p][s] = Math.min(dpB[p][s], dpB[p-1][s-BPacks[p]] + 1);
					
					if(occurences.containsKey(s)) {
						minPacks = Math.min(minPacks, dpB[p][s] + occurences.get(s));
						//System.out.println(minPacks + " " + s);
					}
				}
			}
		}
		
		/*for(int p = 0; p < numBPacks; ++p) {
			for(int s = 0; s < totalB; ++s) {
				System.out.print(s + ":" + dpB[p][s] + " ");
			}
			System.out.println();
		}*/
		if(minPacks == Integer.MAX_VALUE) {
			System.out.println("impossible");
		} else {
			System.out.println(minPacks);
		}
	}
}