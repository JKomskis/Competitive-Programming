import java.util.*;

public class CF538C {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int n = in.nextInt();
		int notes = in.nextInt();
		ArrayList<Record> records = new ArrayList<>();
		for(int i = 0; i < notes; ++i) {
			int day = in.nextInt();
			int height = in.nextInt();
			records.add(new Record(day, height));
		}
		//Collections.sort(records);
		
		int maxHeight = records.get(0).height;
		if(records.get(0).day != 1) {
			int day0Height = records.get(0).height+records.get(0).day-1;
			maxHeight = Math.max(maxHeight, day0Height);
		}
		if(records.get(records.size()-1).day != n) {
			int dayNHeight = records.get(records.size()-1).height + (n-records.get(records.size()-1).day);
			maxHeight = Math.max(maxHeight, dayNHeight);
		}
		
		for(int i = 0; i < records.size()-1; ++i) {
			int d1 = records.get(i).day;
			int h1 = records.get(i).height;
			int d2 = records.get(i+1).day;
			int h2 = records.get(i+1).height;
			
			if(Math.abs(h2-h1) > d2-d1) {
				System.out.println("IMPOSSIBLE");
				return;
			}
			int heightDiff = Math.abs(h2-h1);
			int extra = ((d2-d1) - heightDiff) / 2;
			int score = Math.max(h1, h2) + extra;
			maxHeight = Math.max(maxHeight, score);
		}
		
		System.out.println(maxHeight);
		
	}
}

class Record implements Comparable<Record> {
	public int day, height;
	
	public Record(int d, int h) {
		day = d;
		height = h;
	}
	public int compareTo(Record other) {
		return this.day - other.day;
	}
}