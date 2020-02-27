import java.util.*;
import java.lang.*;
import java.io.*;

public class F{
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		int cases = in.nextInt();
		case_:
		for(; cases > 0; --cases){
			int strSize = in.nextInt();
			int constraints = in.nextInt();
			String str = in.next();
			StringBuilder word = new StringBuilder(" " + str);
			int parent[] = new int[word.length()];
			for(int i = 0; i < word.length(); ++i){
				parent[i] = i;
			}
			for(int i = 1; i <= constraints; ++i){
				int n1 = in.nextInt();
				int n2 = in.nextInt();
				union(parent, n1, n2);
			}
			for(int i = 1; i < word.length(); ++i){
				if(word.charAt(i) == '?' && word.charAt(parent[i]) != '?')
					word.setCharAt(i, word.charAt(parent[i]) );
				else if(word.charAt(i) != '?' && word.charAt(parent[i]) != '?')
					if(word.charAt(i) != word.charAt(parent[i])){
						System.out.println(0);
						continue case_;
					}
			}
			word.deleteCharAt(0);
			//System.out.println(word);
			long possible = 1;
			for(int i = 0; i < (word.length()+1)/2; ++i){
				if(word.charAt(i) != '?' && word.charAt(word.length()-1-i) != '?'){
					if(word.charAt(i) != word.charAt(word.length()-1-i)){
						possible = 0;
						break;
					}
				} else if(word.charAt(i) == '?' && word.charAt(word.length()-1-i) != '?'){
					//++possible;
				} else if(word.charAt(i) != '?' && word.charAt(word.length()-1-i) == '?'){
					//++possible;
				} else if(word.charAt(i) == '?' && word.charAt(word.length()-1-i) == '?'){
					//if(possible == 0) possible = 26;
					/*else*/ possible *= 26;
				}
			}
			System.out.println(possible% 1000000007 );
		}
		
	}
	
	public static int union(int[] parent, int n1, int n2){
		if(parent[n2] == n2){
			parent[n2] = n1;
		}
		else{
			parent[n2] = union(parent, n1, parent[n2]);
		}
		return n1;
	}
	
	static class Parser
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
	
}

