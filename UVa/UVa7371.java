import java.util.*;

public class UVa7371 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		while(in.hasNext()) {
			int[] t1 = new int[3];
			int[] t2 = new int[3];
			for(int i = 0; i < 3; ++i) {
				t1[i] = in.nextInt();
			}
			for(int i = 0; i < 3; ++i) {
				t2[i] = in.nextInt();
			}
			
			Arrays.sort(t1);
			Arrays.sort(t2);
			
			if(t1[0] == t2[0] && t1[1] == t2[1] && t1[2] == t2[2]
				&& t1[0]*t1[0] + t1[1]*t1[1] == t1[2]*t1[2]) {
					System.out.println("YES");
			} else {
				System.out.println("NO");
			}
		}
	}
}