import java.util.*;
import java.io.*;


class Vertex implements Comparable<Vertex>{
	public int id;
	public int dist = Integer.MAX_VALUE;
	public ArrayList<Integer> neighbors = new ArrayList<>();
	public int compareTo(Vertex other){
		if(this.dist < other.dist)
			return -1;
		return 1;
	}
}


public class EZDIJKST{
	public static void main(String[] args) throws Exception{
		Parser in = new Parser(System.in);
		int cases = in.nextInt();
		int numVertices;
		int numEdges;
		for(int i = 1; i <= cases; ++i){
			numVertices = in.nextInt();
			numEdges = in.nextInt();
			Vertex graph[] = new Vertex[numVertices+1];
			for(int j = 1; j <= numVertices; ++j){
				graph[j] = new Vertex();
				graph[j].id = j;
			}
			int cost[][] = new int[numVertices+1][numVertices+1];
			boolean visited[] = new boolean[numVertices+1];
			PriorityQueue<Vertex> queue = new PriorityQueue<>();
			for(int j = 0; j < numVertices; ++j){
				visited[j] = false;
			}
			for(int j = 1; j <= numEdges; ++j){
				int a = in.nextInt();
				int b = in.nextInt();
				int c = in.nextInt();
				cost[a][b] = c;
				graph[a].neighbors.add(b);
			}
			int origin = in.nextInt();
			int dest = in.nextInt();
			graph[origin].dist = 0;
			visited[origin] = true;
			queue.add(graph[origin]);
			while(queue.size() != 0){
				if(visited[dest]) break;
				Vertex current = queue.poll();
				for(int j : current.neighbors){
					int newDist = current.dist + cost[current.id][j];
					if(newDist < graph[j].dist){
						queue.remove(j);
						graph[j].dist = newDist;
						queue.add(graph[j]);
					}
				}
				visited[current.id] = true;
			}
			System.out.println(graph[dest].dist == Integer.MAX_VALUE ? 
				"NO" : graph[dest].dist);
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