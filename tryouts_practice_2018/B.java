import java.util.*;
import java.io.*;

public class B {
	public static void main(String[] args) {
		FastScanner in = new FastScanner();
		
		int cases = in.nextInt();
		while(cases-- > 0) {
			int battlefields = in.nextInt();
			int numGreen = in.nextInt();
			int numBlue = in.nextInt();
			Queue<Integer> surGreen = new LinkedList<Integer>();
			Queue<Integer> surBlue = new LinkedList<Integer>();
			
			PriorityQueue<Integer> greenArmy = new PriorityQueue<Integer>(numGreen, Collections.reverseOrder());
			PriorityQueue<Integer> blueArmy = new PriorityQueue<Integer>(numGreen, Collections.reverseOrder());
			
			for(int i = 0; i < numGreen; ++i) {
				greenArmy.add(in.nextInt());
			}
			for(int i = 0; i < numBlue; ++i) {
				blueArmy.add(in.nextInt());
			}
			
			while(greenArmy.size() != 0 && blueArmy.size() != 0) {
				for(int b = 0; b < battlefields && greenArmy.size() != 0 && blueArmy.size() != 0; ++b) {
					int currGreen = greenArmy.poll();
					int currBlue = blueArmy.poll();
					
					if(currGreen > currBlue) { 
						surGreen.add(currGreen-currBlue);
					} else if(currBlue > currGreen) {
						surBlue.add(currBlue-currGreen);
					}
				}
				while(surGreen.size() != 0) greenArmy.add(surGreen.poll());
				while(surBlue.size() != 0) blueArmy.add(surBlue.poll());
			}
			
			if(greenArmy.size() == 0 && blueArmy.size() == 0) {
				System.out.println("green and blue died");
			} else if(greenArmy.size() == 0) {
				System.out.println("blue wins");
				while(blueArmy.size() != 0) System.out.println(blueArmy.poll());
			} else if(blueArmy.size() == 0) {
				System.out.println("green wins");
				while(greenArmy.size() != 0) System.out.println(greenArmy.poll());
			}
			
			if(cases != 0) System.out.println();
		}
	}
}

class FastScanner  {
	BufferedReader br;
	StringTokenizer st;
	public FastScanner(Reader in) {
		br = new BufferedReader(in);
	}
	public FastScanner() {
		this(new InputStreamReader(System.in));
	}
	String next() {
		while (st == null || !st.hasMoreElements()) {
			try {
				st = new StringTokenizer(br.readLine());
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		return st.nextToken();
	}
	int nextInt() {
		return Integer.parseInt(next());
	}
	long nextLong() {
		return Long.parseLong(next());
	}
	double nextDouble() {
		return Double.parseDouble(next());
	}
	String readNextLine() {
		String str = "";
		try {
			str = br.readLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
		return str;
	}
	int[] readIntArray(int n) {
		int[] a = new int[n];
		for (int idx = 0; idx < n; idx++) {
			a[idx] = nextInt();
		}
		return a;
	}
	long[] readLongArray(int n) {
		long[] a = new long[n];
		for (int idx = 0; idx < n; idx++) {
			a[idx] = nextLong();
		}
		return a;
	}
}