import java.util.*;

public class P4 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		List<String> ids = new ArrayList<>();
		
		while(in.hasNext()) {
			ids.add(in.next());
		}
		
		for(int i = 0; i < ids.size(); ++i) {
			for(int j = i+1; j < ids.size(); ++j) {
				int diffChar = -1;
				boolean similar = true;
				for(int c = 0; c < ids.get(i).length(); ++c) {
					if(ids.get(i).charAt(c) != ids.get(j).charAt(c)) {
						if(diffChar != -1) {
							similar = false;
							break;
						} else {
							diffChar = c;
						}
					}
				}
				if(similar) {
					System.out.println(ids.get(i).substring(0, diffChar) + ids.get(i).substring(diffChar+1));
					return;
				}
			}
		}
	}
}