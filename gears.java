import java.util.*;

public class gears {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases-- > 0) {
			int numGears = in.nextInt();
			int[] gears = new int[numGears];
			int[] targets = new int[numGears];
			for(int g = 0; g < numGears; ++g) {
				gears[g] = in.nextInt();
				targets[g] = in.nextInt();
			}
			
			boolean possible = true;
			boolean clockwise = true;
			long totalOffset = 0;
			long totalTime = 0;
			
			int prevGear = 1;
			
			for(int g = 0; g < numGears; ++g) {
				int currGear = gears[g];
				int targetTooth = targets[g];
				
				int offset = 0;
				if(clockwise) {
					//System.out.println("orig target tooth: " + targetTooth);
					targetTooth -= totalTime % currGear;
					//System.out.println("target tooth + time: " + targetTooth);
					while(targetTooth <= 0) targetTooth += currGear;
					//System.out.println("target tooth + time % currGear: " + targetTooth);
					//offset = targetTooth;
				} else {
					//System.out.println("orig target tooth: " + targetTooth);
					targetTooth += totalTime % currGear;
					//System.out.println("target tooth + time: " + targetTooth);
					targetTooth %= currGear;
					//System.out.println("target tooth + time % currGear: " + targetTooth);
					//offset = currGear - targetTooth;
				}
				offset = targetTooth;
				
				//System.out.println("Time: " + totalTime + " prevGear: " + prevGear + " currGear: " + currGear + " targetTooth: " + targetTooth + " offset: " + offset);
				
				int oneRot = prevGear % currGear;
				int numRots = 0;
				//System.out.println("one rot: " + oneRot);
				if(oneRot == 0 && offset == 0) {
				} else if(oneRot == 0 && offset != 0) {
					possible = false;
					break;
				} else if(offset % oneRot == 0) {
					numRots = offset / oneRot;
				} /*else if (currGear % oneRot == 0) {
					possible = false;
					break;
				} else {
					int tempOffset = offset + currGear;
					while(tempOffset % oneRot != 0) {
						totalOffset += currGear;
					}
					numRots = tempOffset / oneRot;
				}*/ else {
					int curr = 0;
					++numRots;
					
					if(clockwise){
						curr = currGear - oneRot;
						while(curr != 0 && curr != offset) {
							curr -= oneRot;
							curr %= currGear;
							++numRots;
						}
					} else {
						curr = oneRot;
						while(curr != 0 && curr != offset) {
							curr += oneRot;
							curr %= currGear;
							++numRots;
						}
					}
					
					if(curr == 0) {
						possible = false;
						break;
					}
				}
				
				totalTime += prevGear * numRots;
				prevGear = lcm(prevGear, currGear);
				clockwise = !clockwise;
			}
			
			if(possible) {
				System.out.println(totalTime);
			} else {
				System.out.println("Impossible");
			}
		}
	}
	
	private static int lcm(int a, int b) {
		return a * (b / gcd(a, b));
	}

	
	public static int gcd(int a, int b) {
		while (b > 0)
		{
			int temp = b;
			b = a % b; // % is remainder
			a = temp;
		}
		return a;
	}
}