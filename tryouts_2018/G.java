import java.util.*;

public class G {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int products = in.nextInt();
		int k = in.nextInt();
		int[] initialPrice = new int[products];
		int[] finalPrice = new int[products];
		ArrayList<Integer> diff = new ArrayList<>();
		long total = 0;
		
		for(int i = 0; i < products; ++i) {
			initialPrice[i] = in.nextInt();
		}
		for(int i = 0; i < products; ++i) {
			finalPrice[i] = in.nextInt();
			total += finalPrice[i];
		}
		for(int i = 0; i < products; ++i) {
			if(finalPrice[i] > initialPrice[i]) {
				total = total - finalPrice[i] + initialPrice[i];
				--k;
			} else {
				diff.add(initialPrice[i] - finalPrice[i]);
			}
		}
		
		Collections.sort(diff);
		
		int currProduct = 0;
		while(currProduct < k) {
			total += diff.get(currProduct);
			++currProduct;
		}
		
		System.out.println(total);
		
	}
}