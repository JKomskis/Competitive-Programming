import java.util.*;

public class whatdoesthefoxsay {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		in.nextLine();
		while(cases --> 0) {
			String recording = in.nextLine().trim();
			String line = in.nextLine().trim();
			Set<String> animalSounds = new HashSet<>();
			while(!line.equals("what does the fox say?")) {
				animalSounds.add(
					line.substring(
						line.indexOf("goes ")+5
					)
				);
				line = in.nextLine().trim();
			}
			String[] words = recording.split(" ");
			//System.out.println(animalSounds);
			
			for(int i = 0; i < words.length-1; ++i) {
				if(!animalSounds.contains(words[i])) {
					System.out.print(words[i] + " ");
				}
			}
			if(!animalSounds.contains(words[words.length-1])) {
					System.out.print(words[words.length-1]);
			}
			System.out.println();
		}
	}
}