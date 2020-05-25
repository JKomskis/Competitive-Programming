import java.util.*;

public class Moon{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		HashMap<String, Integer> hashmap = new HashMap<String, Integer>();
		//System.out.println(hashmap.get("hi"));
		for(int i = 1; i <= 5; ++i){
			String input = in.nextLine();
			if(hashmap.get(input) != null){
				hashmap.put(input, hashmap.get(input)+1);
			} else {
				hashmap.put(input, 1);
			}
		}
		String c = "";
		int max = -1;
		for(Map.Entry<String, Integer> pair : hashmap.entrySet()){
			if(pair.getValue() > max){
				c = pair.getKey();
				max = pair.getValue();
			}
		}
		System.out.println(c);
		System.out.println(max);
		
	}
}