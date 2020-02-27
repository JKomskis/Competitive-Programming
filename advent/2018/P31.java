import java.util.*;

public class P31 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int num = 0;
		
		while(in.hasNext()) {
			in.next();
			int[] before = new int[4];
			String word = in.next();
			before[0] = Integer.parseInt(word.substring(1, word.length()-1));
			
			word = in.next();
			before[1] = Integer.parseInt(word.substring(0, word.length()-1));
			
			word = in.next();
			before[2] = Integer.parseInt(word.substring(0, word.length()-1));
			
			word = in.next();
			before[3] = Integer.parseInt(word.substring(0, word.length()-1));
			
			int opcode = in.nextInt();
			int arg1 = in.nextInt();
			int arg2 = in.nextInt();
			int arg3 = in.nextInt();
			
			in.next();
			int[] after = new int[4];
			word = in.next();
			after[0] = Integer.parseInt(word.substring(1, word.length()-1));
			
			word = in.next();
			after[1] = Integer.parseInt(word.substring(0, word.length()-1));
			
			word = in.next();
			after[2] = Integer.parseInt(word.substring(0, word.length()-1));
			
			word = in.next();
			after[3] = Integer.parseInt(word.substring(0, word.length()-1));
			
			int behaves = 0;
			//addr
			if(after[arg3] == before[arg1] + before[arg2]) {
				System.out.println("addr");
				++behaves;
			}
			//addi
			if(after[arg3] == before[arg1] + arg2) {
				System.out.println("addi");
				++behaves;
			}
			//mulr
			if(after[arg3] == before[arg1] * before[arg2]) {
				System.out.println("mulr");
				++behaves;
			}
			//muli
			if(after[arg3] == before[arg1] * arg2) {
				System.out.println("muli");
				++behaves;
			}
			//banr
			if(after[arg3] == (before[arg1] & before[arg2])) {
				System.out.println("banr");
				++behaves;
			}
			//bani
			if(after[arg3] == (before[arg1] & arg2)) {
				System.out.println("bani");
				++behaves;
			}
			//borr
			if(after[arg3] == (before[arg1] | before[arg2])) {
				System.out.println("borr");
				++behaves;
			}
			//bori
			if(after[arg3] == (before[arg1] | arg2)) {
				System.out.println("bori");
				++behaves;
			}
			//setr
			if(after[arg3] == before[arg1]) {
				System.out.println("setr");
				++behaves;
			}
			//seti
			if(after[arg3] == arg1) {
				System.out.println("seti");
				++behaves;
			}
			//gtir
			if((after[arg3] == 1 && arg1 > before[arg2])
				|| (after[arg3] == 0 && arg1 <= before[arg2])) {
				System.out.println("gtir");
				++behaves;
			}
			//gtri
			if((after[arg3] == 1 && before[arg1] > arg2)
				|| (after[arg3] == 0 && before[arg1] <= arg2)) {
				System.out.println("gtri");
				++behaves;
			}
			//gtrr
			if((after[arg3] == 1 && before[arg1] > before[arg2])
				|| (after[arg3] == 0 && before[arg1] <= before[arg2])) {
				System.out.println("gtrr");
				++behaves;
			}
			//eqir
			if((after[arg3] == 1 && arg1 == before[arg2])
				|| (after[arg3] == 0 && arg1 != before[arg2])) {
				System.out.println("eqir");
				++behaves;
			}
			//eqri
			if((after[arg3] == 1 && before[arg1] == arg2)
				|| (after[arg3] == 0 && before[arg1] != arg2)) {
				System.out.println("eqri");
				++behaves;
			}
			//eqrr
			if((after[arg3] == 1 && before[arg1] == before[arg2])
				|| (after[arg3] == 0 && before[arg1] != before[arg2])) {
				System.out.println("eqrr");
				++behaves;
			}
			
			System.out.println(behaves);
			
			if(behaves >= 3)
				++num;
		}
		
		System.out.println(num);
	}
}