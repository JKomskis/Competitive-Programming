import java.util.*;
import java.io.*;
import java.lang.*;

public class TREEGAME {
	static int h;
	static int[] tree;
	
	public static void main(String[] args) {
		FastScanner in = new FastScanner();
		
		h = in.nextInt();
		int treeSize = 1 << (h+1);
		tree = new int[treeSize];
		for(int i = 0; i < treeSize; ++i) tree[i] = -1;
		
		int offset = (1 << h) - 1;
		for(int i = 0; i < (1 << h) - 1; ++i) {
			int leafNum = in.nextInt();
			leafNum += offset;
			
			getBestPlacing(leafNum);
			System.out.print(tree[leafNum]);
			if(i != (1 << h) - 2)
				System.out.print(" ");
		}
		System.out.println();
	}
	
	public static void getBestPlacing(int nodeNum) {
		if(nodeNum == 0) {
			tree[nodeNum] = 1;
			return;
		}
		
		int neighbor = ((nodeNum & 1) == 0) ? nodeNum+1 : nodeNum-1;
		
		if(tree[neighbor] == -1) {
			tree[nodeNum] = 1;
		} else {
			int parent = nodeNum >> 1;
			getBestPlacing(parent);
			if(tree[parent] == 0) {
				tree[nodeNum] = 1;
			} else {
				tree[nodeNum] = (tree[neighbor] == 0) ? 1 : 0;
			}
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