import java.util.*;
import java.io.*;

public class A{
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		int cases = in.nextInt();
		for(; cases > 0; --cases){
			int numChannels = in.nextInt();
			HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
			String name = "";
			int channel = 0;
			for(int i = 0; i < numChannels; ++i){
				name = in.next();
				channel = in.nextInt();
				Integer prevFreq = map.get(channel);
				if(prevFreq == null){
					map.put(channel, 1);
				} else {
					map.put(channel, prevFreq+1);
				}
			}
			int maxChannel = channel;
			int maxFreq = map.get(channel);
			for(Map.Entry<Integer, Integer> pair : map.entrySet()){
				if(pair.getValue() > maxFreq || (pair.getValue() == maxFreq && pair.getKey() < maxChannel) ){
					maxChannel = pair.getKey();
					maxFreq = pair.getValue();
				}
			}
			System.out.println(maxChannel);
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