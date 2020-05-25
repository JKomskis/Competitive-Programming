import java.util.*;

public class Little{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		
		int hits = 0;
		int strikes = 0;
		int runs = 0;
		int outs = 0;
		boolean first = true;
		while(in.hasNext()){
			String pitch = in.next();
			if(first){
				pitch = pitch.substring(1);
				first = false;
			}
			pitch = pitch.substring(1, pitch.length()-1);
			String swing = in.next();
			swing = swing.substring(0, 1);
			//System.out.println("'" + pitch + "'" + " " + swing);
			if(pitch.equals("FB") && swing.equals("F")){
				runs += hits + 1;
				hits = 0;
				strikes = 0;
			} else if (pitch.equals("FB") && swing.equals("S")){
				++strikes;
			} else if (pitch.equals("C") && swing.equals("F")){
				++strikes;
			} else if (pitch.equals("C") && swing.equals("S")){
				++hits;
				strikes = 0;
			}
			
			if(strikes == 3){
				++outs;
				strikes = 0;
			}
			if(hits == 4){
				++runs;
				--hits;
			}
			if(outs == 3){
				break;
			}
			//System.out.println("hits " + hits + " strikes " + strikes + " runs " + runs + " outs " + outs);
		
		}
		System.out.println(runs);
		
	}
}