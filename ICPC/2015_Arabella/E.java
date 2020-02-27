import java.util.*;
import java.lang.*;
import java.io.*;

public class E{
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		int cases = in.nextInt();
		for(; cases > 0; --cases){
			int n = in.nextInt();
			int num;
			if(n == 1){
				System.out.println(0);
				continue;
			}
			ArrayList<Integer> arr= new ArrayList<Integer>();
			//HashSet<Integer> set = new HashSet<Integer>();
			for(int i = 1; i <= n; ++i){
				arr.add(in.nextInt());
			}
			//arr.addAll(set);
			Collections.sort(arr);
			/*for(int z : arr){
				System.out.println(z);
			}*/
			int pairs = 0;
			for(int i = 0; i < arr.size()-1; ++i){
				//System.out.println("Test:" + arr.get(i));
				int pos = binSearch(arr, arr.get(i)+31, i+1, arr.size()-1);
				//System.out.println("Pos: " + pos);
				if(pos != -1){
					pairs += pos-i;
				}
				//System.out.println("Pairs: " + pairs);
			}
			System.out.println(pairs);
		}
		
	}
	
	public static int binSearch(ArrayList<Integer> arr, int target, int start, int end){
		//System.out.println("binsearch: " + target + " " + start + " " + end);
		if(start == end){
			if(arr.get(start) <= target)
				return start;
			else
				return -1;
		}
		int middle = start + (end-start)/2;
		if(arr.get(middle) == target && middle != end && arr.get(middle+1) != target){
			return middle;
		} else if(arr.get(middle) > target){
			if(middle == start){
				if(arr.get(start) <= target)
					return start;
				else
					return -1;
			} else if(arr.get(middle-1) < target){
				return middle-1;
			} else{
				return binSearch(arr, target, start, middle);
			}
		} else /*if(arr.get(middle) < target)*/{
			if(middle == end){
				return middle;
			} else if(arr.get(middle+1) > target){
				return middle;
			} else /*if(arr.get(middle+1) <= target)*/{
				return binSearch(arr, target, middle+1, end);
			}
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