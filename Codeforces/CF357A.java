import java.util.*;

public class CF357A {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int m = in.nextInt();
		int[] quant = new int[m];
		for(int i = 0; i < m; ++i) {
			quant[i] = in.nextInt();
		}
		int x = in.nextInt();
		int y = in.nextInt();
		
		int totalStu = 0;
		for(int passScore = 0; passScore < m; ++passScore) {
			totalStu += quant[passScore];
			if(totalStu >= x) {
				int other = 0;
				for(int j = passScore+1; j < m; ++j) {
					other += quant[j];
				}
				if(totalStu >= x && totalStu <= y && other >= x && other <= y) {
					System.out.println(passScore+2);
					return;
				}
				
			}
			if(totalStu > y) {
				break;
			}
		}
		System.out.println(0);
	}
}