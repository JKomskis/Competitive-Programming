import java.util.*;

public class UVA594{

	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		while(in.hasNext()){
			
			int input = in.nextInt();
			int original = input;
			int result = 0;
			
			for(int i = 0; i < 4; ++i){
				int mask = 255;
				
				int word = mask & input;
				
				word <<= (3-i)*8;
				result += word;
				
				input >>= 8;
			}
			
			System.out.println(original + " converts to " + result);
		}
	}
}