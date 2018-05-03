//http://www.spoj.com/problems/GERGOVIA/
import java.io.*;
import java.util.*;

class GERGOVIA {
	
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		
		int n = in.nextInt();
		while(n != 0) {
			ArrayList<Integer> buyAmts = new ArrayList<>(n);
			ArrayList<Integer> buyPoss = new ArrayList<>(n);
			ArrayList<Integer> sellAmts = new ArrayList<>(n);
			ArrayList<Integer> sellPoss = new ArrayList<>(n);
			for(int i = 0; i < n; ++i) {
				int num = in.nextInt();
				if(num >= 0) {
					buyAmts.add(num);
					buyPoss.add(i);
				} else {
					sellAmts.add(num);
					sellPoss.add(i);
				}
			}
			
			long totalWork = 0;
		
			int curSellPos = 0;
			for(int b = 0; b < buyAmts.size(); ++b) {
				int s = curSellPos;
				while(buyAmts.get(b) != 0 && s < sellAmts.size()) {
					int min = Math.min(buyAmts.get(b), -sellAmts.get(s));
					buyAmts.set(b, buyAmts.get(b) - min);
					sellAmts.set(s, sellAmts.get(s) + min);
					totalWork += min * ( Math.abs(buyPoss.get(b) - sellPoss.get(s)) );
					
					if(sellAmts.get(s) == 0) {
						++curSellPos;
						++s;
					}
				}
			}
			
			System.out.println(totalWork);	
			
			n = in.nextInt();			
		}
		
		
	}

}

class Parser
{
   final private int BUFFER_SIZE = 1 << 16;
 
   private DataInputStream din;
   private byte[] buffer;
   private int bufferPointer, bytesRead;
 
   public Parser(InputStream in)
   {
      din = new DataInputStream(in);
      buffer = new byte[BUFFER_SIZE];
      bufferPointer = bytesRead = 0;
   }
 
   public long nextLong() throws Exception
   {
      long ret = 0;
      byte c = read();
      while (c <= ' ') c = read();
      boolean neg = c == '-';
      if (neg) c = read();
      do
      {
         ret = ret * 10 + c - '0';
         c = read();
      } while (c > ' ');
      if (neg) return -ret;
      return ret;
   }
 
   //reads in the next string
   public String next() throws Exception
   {
      StringBuilder ret =  new StringBuilder();
      byte c = read();
      while (c <= ' ') c = read();
      do
      {
         ret = ret.append((char)c);
         c = read();
      } while (c > ' ');
      return ret.toString();
   }
 
   public int nextInt() throws Exception
   {
      int ret = 0;
      byte c = read();
      while (c <= ' ') c = read();
      boolean neg = c == '-';
      if (neg) c = read();
      do
      {
         ret = ret * 10 + c - '0';
         c = read();
      } while (c > ' ');
      if (neg) return -ret;
      return ret;
   }
 
   private void fillBuffer() throws Exception
   {
      bytesRead = din.read(buffer, bufferPointer = 0, BUFFER_SIZE);
      if (bytesRead == -1) buffer[0] = -1;
   }
 
   private byte read() throws Exception
   {
      if (bufferPointer == bytesRead) fillBuffer();
      return buffer[bufferPointer++];
   }
}