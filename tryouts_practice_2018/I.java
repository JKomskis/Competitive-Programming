import java.util.*;

public class I {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numArrays = in.nextInt();
		int numQueries = in.nextInt();
		
		HashMap<String, ArrayList<Integer>> map = new HashMap<>();
		for(int i = 0; i < numArrays; ++i) {
			String name = in.next();
			int ba = in.nextInt();
			int es = in.nextInt();
			int d = in.nextInt();
			int[] lb = new int[d];
			int[] ub = new int[d];
			for(int j = 0; j < d; ++j) {
				lb[j] = in.nextInt();
				ub[j] = in.nextInt();
			}
			
			map.put(name, generateC(ba, es, d, lb, ub));
		}
		
		for(int q = 0; q < numQueries; ++q) {
			String name = in.next();
			ArrayList<Integer> C = map.get(name);
			int[] indices = new int[C.size()-1];
			int address = C.get(0);
			for(int i = 1; i < C.size(); ++i) {
				indices[i-1] = in.nextInt();
				address += C.get(i) * indices[i-1];
			}
			
			System.out.print(name + "[" + indices[0]);
			for(int i = 1; i < indices.length; ++i) {
				System.out.print(", " + indices[i]);
			}
			System.out.print("] = ");
			System.out.println(address);
		}
	}
	
	public static ArrayList<Integer> generateC(int ba, int es, int d, int[] lb, int[] ub) {
		ArrayList<Integer> C = new ArrayList<>(d+1);
		for(int i = 0; i < d+1; ++i) {
			C.add(0);
		}
		
		C.set(d, es);
		for(int i = d-1; i > 0; --i) {
			C.set(i, C.get(i+1) * (ub[i] - lb[i] + 1));
		}
		
		C.set(0, ba);
		for(int i = 1; i < C.size(); ++i) {
			C.set(0, C.get(0) - C.get(i) * lb[i-1]);
		}
		
		return C;
	}
}