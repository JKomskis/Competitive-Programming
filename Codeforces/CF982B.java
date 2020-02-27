import java.util.*;
import java.io.*;
import java.lang.*;

public class CF982B {
	public static void main(String[] args) {
		FastScanner in = new FastScanner();
		
		int numRows = in.nextInt();
		
		PriorityQueue<Row> emptyRows = new PriorityQueue<>(numRows, new IncreasingRowComparator());
		PriorityQueue<Row> oneSeatRows = new PriorityQueue<>(numRows, (new IncreasingRowComparator()).reversed());
		for(int i = 1; i <= numRows; ++i) {
			emptyRows.offer(new Row(i, in.nextInt()));
		}
		
		String busRiders = in.next();
		for(int i = 0; i < busRiders.length(); ++i) {
			if(busRiders.charAt(i) == '0') {
				Row row = emptyRows.poll();
				System.out.print(row.rowNumber + " ");
				oneSeatRows.offer(row);
			} else {
				System.out.print(oneSeatRows.poll().rowNumber + " ");
			}
		}
		System.out.println();
	}
}

class Row {
	public long rowNumber, rowWidth;
	
	public Row(long rowNumber, long rowWidth) {
		this.rowNumber = rowNumber;
		this.rowWidth = rowWidth;
	}
}

class IncreasingRowComparator implements Comparator<Row> {
	public int compare(Row a, Row b) {		
		if(a.rowWidth < b.rowWidth) {
			return -1;
		} else {
			return 1;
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