import java.util.*;

public class P45 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		List<Nanobot> bots = new ArrayList<>();
		
		int maxR = 0;
		int maxIdx = 0;
		while(in.hasNext()) {
			String word = in.next();
			String[] parts = word.split(",");
			int x = Integer.parseInt(parts[0].substring(5));
			int y = Integer.parseInt(parts[1]);
			int z = Integer.parseInt(parts[2].substring(0, parts[2].length()-1));
			word = in.next();
			int r = Integer.parseInt(word.substring(2));
			
			bots.add(new Nanobot(x, y, z, r));
			if(r > maxR) {
				maxR = r;
				maxIdx = bots.size()-1;
			}
		}
		
		int inRange = 0;
		Nanobot max = bots.get(maxIdx);
		for(Nanobot nb: bots) {
			if(getDist(max, nb) <= max.r) {
				++inRange;
				//System.out.println(nb.x + " " + nb.y + " " + nb.z + " " + nb.r);
			}
		}
		System.out.println(inRange);
	}
	
	public static int getDist(Nanobot a, Nanobot b) {
		return Math.abs(a.x - b.x) + Math.abs(a.y - b.y) + Math.abs(a.z - b.z);
	}
}

class Nanobot {
	public int x, y, z, r;
	
	public Nanobot(int x, int y, int z, int r) {
		this.x = x;
		this.y = y;
		this.z = z;
		this.r = r;
	}
}