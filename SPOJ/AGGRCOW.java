import java.util.*;
import java.io.*;
import java.lang.*;

public class AGGRCOW{
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		int cases = in.nextInt();
		for(; cases > 0; --cases){
			int stalls = in.nextInt();
			int cows = in.nextInt();
			
			int stall_pos[] = new int[stalls]; 
			for(int i = 0; i < stalls; ++i){
				stall_pos[i] = in.nextInt();
			}
			Arrays.sort(stall_pos);
			int high = stall_pos[stalls-1] - stall_pos[0];
			int low = 1;
			int middle = 0;
			int max = 1;
			binsearch:
			while(low <= high){
				int cows_left = cows;
				int curr_pos = 0;
				middle = low + (high-low)/2;
				//System.out.println(low + " " + middle + " " + high);
				int curr = stall_pos[curr_pos];
				--cows_left;
				int next = stall_pos[curr_pos]+middle;
				while(cows_left > 0){
					if(curr_pos >= stalls){
						high = middle-1;
						continue binsearch;
					}
					//System.out.println("Cows left: " + cows_left + " next: " + next + " trying " + stall_pos[curr_pos]);
					//System.out.println("test: " + (next - stall_pos[curr_pos]));
					if(stall_pos[curr_pos] >= next) {
						next = stall_pos[curr_pos]+middle;
						--cows_left;
					}
					++curr_pos;
				}
				max = middle;
				low = middle+1;
			}
			System.out.println(max);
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