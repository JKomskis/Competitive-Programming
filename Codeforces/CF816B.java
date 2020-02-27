import java.util.*;
import java.io.*;

public class CF816B {
	public static void main(String[] args) {
		FastReader in = new FastReader(System.in);
        PrintWriter out = new PrintWriter(System.out);
		
		int numRecipes = in.nextInt();
		int threshold = in.nextInt();
		int numQuestions = in.nextInt();
		
		//record recommended temperatures
		int[] recommendations = new int[200002];
		for(int i = 0; i < numRecipes; ++i) {
			int lowerBound = in.nextInt();
			int upperBound = in.nextInt();
			
			recommendations[lowerBound] += 1;
			recommendations[upperBound+1] -=1;
		}
		
		//convert to prefix sum array
		int currentRecommendations = 0;
		for(int i = 1; i < recommendations.length; ++i) {
			currentRecommendations += recommendations[i];
			if(currentRecommendations >= threshold) {
				recommendations[i] = recommendations[i-1]+1;
			} else {
				recommendations[i] = recommendations[i-1];
			}
		}
		
		//use prefix sum to answer queries
		for(int i = 0; i < numQuestions; ++i) {
			int lowerBound = in.nextInt();
			int upperBound = in.nextInt();
			
			out.println(recommendations[upperBound] - recommendations[lowerBound-1]);
		}
		
		out.close();
	}
}

class FastReader {
	private InputStream stream;
	private byte[] buf = new byte[8192];
	private int curChar;
	private int pnumChars;
	private FastReader.SpaceCharFilter filter;

	public FastReader(InputStream stream) {
		this.stream = stream;
	}

	private int pread() {
		if (pnumChars == -1) {
			throw new InputMismatchException();
		}
		if (curChar >= pnumChars) {
			curChar = 0;
			try {
				pnumChars = stream.read(buf);
			} catch (IOException e) {
				throw new InputMismatchException();
			}
			if (pnumChars <= 0) {
				return -1;
			}
		}
		return buf[curChar++];
	}

	public int nextInt() {
		int c = pread();
		while (isSpaceChar(c))
			c = pread();
		int sgn = 1;
		if (c == '-') {
			sgn = -1;
			c = pread();
		}
		int res = 0;
		do {
			if (c == ',') {
				c = pread();
			}
			if (c < '0' || c > '9') {
				throw new InputMismatchException();
			}
			res *= 10;
			res += c - '0';
			c = pread();
		} while (!isSpaceChar(c));
		return res * sgn;
	}

	private boolean isSpaceChar(int c) {
		if (filter != null) {
			return filter.isSpaceChar(c);
		}
		return isWhitespace(c);
	}

	private static boolean isWhitespace(int c) {
		return c == ' ' || c == '\n' || c == '\r' || c == '\t' || c == -1;
	}

	private interface SpaceCharFilter {
		public boolean isSpaceChar(int ch);

	}
 
}