import java.util.*;

public class CF100712J {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		cases:
		while(cases --> 0) {
			int numStudents = in.nextInt();
			int numPackets = in.nextInt();
			
			int[] studentAgeFreq = new int[16];
			for(int i = 0; i < numStudents; ++i) {
				int age = in.nextInt();
				++studentAgeFreq[age];
			}
			
			int[] packetFreq = new int[51];
			for(int i = 0; i < numPackets; ++i) {
				int amt = in.nextInt();
				++packetFreq[amt];
			}
			
			int currAge = 15;
			int currPacket = 50;
			
			while(currAge != 0) {
				//get next student age with a least one student
				while(studentAgeFreq[currAge] == 0) {
					//if we get through all the ages, we know we've satisfied all the students
					if(currAge < 1) {
						System.out.println("YES");
						continue cases;
					}
					--currAge;
				}
				
				
				//get next candy packet with frequency >= frequency of current age
				while(packetFreq[currPacket] < studentAgeFreq[currAge]) {
					//if we get through all the candy packets, we know we haven't satisfied all the students
					if(currPacket < 1) {
						System.out.println("NO");
						continue cases;
					}
					--currPacket;
				}
				
				--currAge;
				--currPacket;
			}
			
		}
	}
}