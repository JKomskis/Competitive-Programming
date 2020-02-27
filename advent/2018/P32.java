import java.util.*;

public class P32 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int[] registers = new int[4];
		
		while(in.hasNext()) {
			int opcode = in.nextInt();
			int arg1 = in.nextInt();
			int arg2 = in.nextInt();
			int arg3 = in.nextInt();
			
			switch(opcode) {
				case 13:
					registers[arg3] = registers[arg1] + registers[arg2];
					break;
				case 10:
					registers[arg3] = registers[arg1] + arg2;
					break;
				case 14:
					registers[arg3] = registers[arg1] * registers[arg2];
					break;
				case 5:
					registers[arg3] = registers[arg1] * arg2;
					break;
				case 0:
					registers[arg3] = registers[arg1] & registers[arg2];
					break;
				case 6:
					registers[arg3] = registers[arg1] & arg2;
					break;
				case 7:
					registers[arg3] = registers[arg1] | registers[arg2];
					break;
				case 4:
					registers[arg3] = registers[arg1] | arg2;
					break;
				case 2:
					registers[arg3] = registers[arg1];
					break;
				case 15:
				registers[arg3] = arg1;
					break;
				case 8:
					if(arg1 > registers[arg2]) registers[arg3] = 1;
					else registers[arg3] = 0;
					break;
				case 11:
					if(registers[arg1] > arg2) registers[arg3] = 1;
					else registers[arg3] = 0;
					break;
				case 9:
					if(registers[arg1] > registers[arg2]) registers[arg3] = 1;
					else registers[arg3] = 0;
					break;
				case 3:
					if(arg1 == registers[arg2]) registers[arg3] = 1;
					else registers[arg3] = 0;
					break;
				case 12:
					if(registers[arg1] == arg2) registers[arg3] = 1;
					else registers[arg3] = 0;
					break;
				case 1:
					if(registers[arg1] == registers[arg2]) registers[arg3] = 1;
					else registers[arg3] = 0;
					break;
			}
		}
		System.out.println(registers[0]);
	}
	/*public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		String[] opcodes = new String[16];
		List<Integer> samples = new ArrayList<>();
		List<Set<String>> possibilities = new ArrayList<>();
		
		while(in.hasNext()) {
			possibilities.add(new HashSet<>());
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
			
			samples.add(opcode);
			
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
			
			//addr
			if(after[arg3] == before[arg1] + before[arg2]) {
				System.out.println("addr");
				possibilities.get(possibilities.size()-1).add("addr");
				
			}
			//addi
			if(after[arg3] == before[arg1] + arg2) {
				System.out.println("addi");
				possibilities.get(possibilities.size()-1).add("addi");
				
			}
			//mulr
			if(after[arg3] == before[arg1] * before[arg2]) {
				System.out.println("mulr");
				possibilities.get(possibilities.size()-1).add("mulr");
				
			}
			//muli
			if(after[arg3] == before[arg1] * arg2) {
				System.out.println("muli");
				possibilities.get(possibilities.size()-1).add("muli");
				
			}
			//banr
			if(after[arg3] == (before[arg1] & before[arg2])) {
				System.out.println("banr");possibilities.get(possibilities.size()-1).add("banr");
				
			}
			//bani
			if(after[arg3] == (before[arg1] & arg2)) {
				System.out.println("bani");
				possibilities.get(possibilities.size()-1).add("bani");
				
			}
			//borr
			if(after[arg3] == (before[arg1] | before[arg2])) {
				System.out.println("borr");
				possibilities.get(possibilities.size()-1).add("borr");
				
			}
			//bori
			if(after[arg3] == (before[arg1] | arg2)) {
				System.out.println("bori");
				possibilities.get(possibilities.size()-1).add("bori");
				
			}
			//setr
			if(after[arg3] == before[arg1]) {
				System.out.println("setr");
				possibilities.get(possibilities.size()-1).add("setr");
				
			}
			//seti
			if(after[arg3] == arg1) {
				System.out.println("seti");
				possibilities.get(possibilities.size()-1).add("seti");
				
			}
			//gtir
			if((after[arg3] == 1 && arg1 > before[arg2])
				|| (after[arg3] == 0 && arg1 <= before[arg2])) {
				System.out.println("gtir");
				possibilities.get(possibilities.size()-1).add("gtir");
				
			}
			//gtri
			if((after[arg3] == 1 && before[arg1] > arg2)
				|| (after[arg3] == 0 && before[arg1] <= arg2)) {
				System.out.println("gtri");
				possibilities.get(possibilities.size()-1).add("gtri");
				
			}
			//gtrr
			if((after[arg3] == 1 && before[arg1] > before[arg2])
				|| (after[arg3] == 0 && before[arg1] <= before[arg2])) {
				System.out.println("gtrr");
				possibilities.get(possibilities.size()-1).add("gtrr");
				
			}
			//eqir
			if((after[arg3] == 1 && arg1 == before[arg2])
				|| (after[arg3] == 0 && arg1 != before[arg2])) {
				System.out.println("eqir");
				possibilities.get(possibilities.size()-1).add("eqir");
				
			}
			//eqri
			if((after[arg3] == 1 && before[arg1] == arg2)
				|| (after[arg3] == 0 && before[arg1] != arg2)) {
				System.out.println("eqri");
				possibilities.get(possibilities.size()-1).add("eqri");
				
			}
			//eqrr
			if((after[arg3] == 1 && before[arg1] == before[arg2])
				|| (after[arg3] == 0 && before[arg1] != before[arg2])) {
				System.out.println("eqrr");
				possibilities.get(possibilities.size()-1).add("eqrr");
				
			}
		}
		
		boolean done = false;
		while(!done) {
			for(int i = 0; i < possibilities.size(); ++i) {
				if(possibilities.get(i).size() == 1) {
					String op = "";
					for(String str: possibilities.get(i)) {
						op = str;
					}
					opcodes[samples.get(i)] = op;
					System.out.println("FOUND: " + samples.get(i) + " " + op);
					for(int j = 0; j < possibilities.size(); ++j) {
						possibilities.get(j).remove(op);
					}
					for(int j = 0; j < possibilities.size(); ++j) {
						if(samples.get(j) == 5 || samples.get(j) == 15) {
							System.out.println(samples.get(j) + " " + possibilities.get(j));
						}
					}
				}
			}
			
			done = true;
			for(int i = 0; i < opcodes.length; ++i) {
				if(opcodes[i] == null) {
					done = false;
					break;
				}
			}
		}
		
		for(int i = 0; i < opcodes.length; ++i) {
			System.out.println(i + " " + opcodes[i]);
		}
	}*/
}