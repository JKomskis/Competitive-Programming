import java.util.*;
import java.io.*;

public class D{
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		int cases = in.nextInt();
		for(; cases > 0; --cases){
			int a = in.nextInt();
			int b = in.nextInt();
			int paths = 0;;
			int add = 0;
			if(b == 0){
				paths = 2;
			} else if (b >= a){
				paths = 0;
			} else {
				paths = 1;
				int diff = a-b;
				int shift = diff % 31;
				add = diff / 31;
				//System.out.println(add * 147483634);
				/*for(int i = 0; i < diff; ++i){
					paths  <<= 1;
					if(paths >= 1000000007){
						paths = paths-1000000007;
					}
				}*/
				if(shift == 0){
					paths = 0;
				} else {
					paths <<= shift;
				}
			}
			System.out.println(paths % 1000000007);
			System.out.println(add * 73741817 * 2);
			System.out.println((paths % 1000000007) + (add * 73741817 * 2) );
			//System.out.println(1<<30);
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