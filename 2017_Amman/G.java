import java.util.*;
import java.io.*;

public class G{
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		int cases = in.nextInt();
		int[] arr = new int[2000];
		int[] prefixSum = new int[2000];
		for(; cases > 0; --cases){
			int n = in.nextInt();
			for(int i = 0; i < n; ++i){
				arr[i] = in.nextInt();
			}
			prefixSum[0] = arr[0];
			for(int i = 1; i < n; ++i){
				prefixSum[i] = prefixSum[i-1] + arr[i];
				//System.out.print(prefixSum[i] + " ");
			}
			
			int possible = n;
			for(int i = 2; i <= n; ++i){
				idx_loop:
				for(int idx = 0; idx < n-i+1; ++idx){
					//System.out.println("i: " + i + " idx: " + idx);
					int sum = 0;
					if(idx == 0){
						sum = prefixSum[idx+i-1];
					} else {
						sum = prefixSum[idx+i-1]-prefixSum[idx-1];
					}
					for(int curr = idx; curr < idx+i; ++curr){
						//System.out.println("curr: " + curr);
						//System.out.println("Sum: " + sum + " arr[curr]: " + arr[curr]);
						if(sum % arr[curr] != 0){
							continue idx_loop;
						}
					}
					++possible;
					//System.out.println("incremented");
				}
			}
			System.out.println(possible);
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