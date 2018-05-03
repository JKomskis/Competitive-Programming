//http://www.spoj.com/problems/PT07Y/
import java.util.*;
import java.io.*;

public class PT07Y{
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		int nodes = in.nextInt();
		int edges = in.nextInt();
		if(nodes != edges+1){
			System.out.println("NO");
			return;
		}
		Queue<Integer> queue = new LinkedList<Integer>();
		Node node[] = new Node[nodes+1];
		for(int i = 0; i < nodes+1; ++i){
			node[i] = new Node();
		}
		for(int i = 1; i <= edges; ++i){
			int a = in.nextInt();
			int b = in.nextInt();
			node[a].addNeighbor(b);
			node[b].addNeighbor(a);
		}
		HashSet<Integer> visited = new HashSet<Integer>();
		queue.add(1);
		while(queue.size() != 0){
			int curr = queue.poll();
			if(visited.contains(curr)){
				System.out.println("NO");
				return;
			} else {
				visited.add(curr);
			}
			List<Integer> neighbors = node[curr].getNeighbors();
			for(int n : neighbors){
				if(!visited.contains(n))
					queue.add(n);
			}
		}
		if(visited.size() != nodes){
			System.out.println("NO");
		} else {
			System.out.println("YES");
		}
	}
}

class Node{
	List<Integer> neighbors = new LinkedList<Integer>();
	
	public Node(){
		neighbors = new LinkedList<>();
	}
	public void addNeighbor(int n){
		neighbors.add(n);
	}
	public List<Integer> getNeighbors(){
		return neighbors;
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