import java.util.*;

public class zipfsong {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numSongs = in.nextInt();
		int numToSelect = in.nextInt();
		
		PriorityQueue<Song> bestSongs = new PriorityQueue<Song>(numSongs, new ZipfSongComparator());
		
		for(int i = 1; i <= numSongs; ++i) {
			bestSongs.add(new Song(i, in.nextLong(), in.next()));
		}
		
		for(int i = 0; i < numToSelect; ++i) {
			Song bestSong = bestSongs.poll();
			System.out.println(bestSong.name);
		}
	}
}

class Song {
	public int position;
	public long numPlays;
	public String name;
	
	public Song(int position, long numPlays, String name) {
		this.position = position;
		this.numPlays = numPlays;
		this.name = name;
	}
}

class ZipfSongComparator implements Comparator<Song>{
	@Override
	public int compare(Song a, Song b) {		
		if(a.numPlays > b.numPlays * (double)(b.position) / (double)(a.position)) {
			return -1;
		} else if(a.numPlays < b.numPlays * (double)(b.position) / (double)(a.position)) {
			return 1;
		} else {
			return a.position - b.position;
		}
	}
}