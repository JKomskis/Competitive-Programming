import java.util.*;

public class D {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int kStrength = in.nextInt();
		int numDragons = in.nextInt();
		
		Dragon[] dragons = new Dragon[numDragons];
		for(int d = 0; d < numDragons; ++d) {
			dragons[d] = new Dragon(in.nextInt(), in.nextInt());
		}
		Arrays.sort(dragons);
		
		for(int d = 0; d < numDragons; ++d) {
			if(kStrength <= dragons[d].strength) {
				System.out.println("NO");
				return;
			} else {
				kStrength += dragons[d].bonus;
			}
		}
		System.out.println("YES");
	}

}

class Dragon implements Comparable<Dragon> {
	public int strength;
	public int bonus;
	
	public Dragon(int s, int b) {
		strength = s;
		bonus = b;
	}
	
	public int compareTo(Dragon other) {
		if(this.strength <= other.strength) {
			return -1;
		} else {
			return 1;
		}
	}
}