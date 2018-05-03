import java.util.*;

public class UVa12504 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		
		for(int i = 1; i <= cases; ++i) {
			String input = in.next();
			HashMap<String, String> oldDict = getDict(input);
			
			input = in.next();
			HashMap<String, String> newDict = getDict(input);
			
			HashSet<String> added = new HashSet<String>(newDict.keySet());
			List<String> modified = new ArrayList<String>();
			List<String> removed = new ArrayList<String>();
			for(Map.Entry<String, String> entry: oldDict.entrySet()){
				if(!newDict.containsKey(entry.getKey())) {
					removed.add(entry.getKey());
				} else if(!newDict.get(entry.getKey()).equals(entry.getValue())) {
					modified.add(entry.getKey());
				}
				
				added.remove(entry.getKey());
					
			}
			
			List<String> addedList = new ArrayList<>(added);
			
			if(addedList.size() == 0 && modified.size() == 0 && removed.size() == 0) {
				System.out.println("No changes");
			} else {
				if(addedList.size() != 0) {
					Collections.sort(addedList);
					System.out.println("+" + String.join(",", addedList));
				}
				if(removed.size() != 0) {
					Collections.sort(removed);
					System.out.println("-" + String.join(",", removed));
				}
				if(modified.size() != 0) {
					Collections.sort(modified);
					System.out.println("*" + String.join(",", modified));
				}
			}
			
			System.out.println();
			
		}
	}
	
	public static HashMap<String, String> getDict(String input) {
		HashMap<String, String> dict = new HashMap<>();
		
		input = input.substring(1, input.length()-1);
		
		String[] entries = input.split(",");
		if(entries[0].equals("")) return dict;
		
		for(String entry: entries) {
			dict.put( entry.substring(0, entry.indexOf(":")), entry.substring(entry.indexOf(":")+1) );
		}
		
		return dict;
	}
}