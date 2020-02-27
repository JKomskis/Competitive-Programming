import java.util.*;

public class P41 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int[] registers = new int[6];
		in.next();
		int ip = in.nextInt();
		
		List<Instruction> program = new ArrayList<>();
		
		while(in.hasNext()) {
			String op = in.next();
			int arg1 = in.nextInt();
			int arg2 = in.nextInt();
			int arg3 = in.nextInt();
			program.add(new Instruction(op, arg1, arg2, arg3));
		}
		
		registers[0] = 0;
		int last = 0;
		HashSet<Integer> seen = new HashSet<>();
		
		while(registers[ip] < program.size()) {
			Instruction curr = program.get(registers[ip]);
			
			/*if(registers[ip] == 28){
				for(int i = 0; i < registers.length; ++i) {
					System.out.print(registers[i] + " ");
				}
				System.out.print(Integer.toBinaryString(registers[3]));
				System.out.println();
			}*/
			/*if(registers[5] == 2) {
				registers[5] = registers[4]/256 - 1;
			}*/
			if(registers[ip] == 28){
				if(seen.contains(registers[3])) {
					System.out.println("seen " + registers[3]);
					System.out.println("last " + last);
					return;
				} else {
					seen.add(registers[3]);
					last = registers[3];
				}
				if(seen.size() % 1000000 == 0) {
					System.out.println(seen.size());
				}
			}
			
			
			//if(registers[ip] == 28) return;
			
			switch(curr.op) {
				case "addr":
					registers[curr.arg3] = registers[curr.arg1] + registers[curr.arg2];
					break;
				case "addi":
					registers[curr.arg3] = registers[curr.arg1] + curr.arg2;
					break;
				case "mulr":
					registers[curr.arg3] = registers[curr.arg1] * registers[curr.arg2];
					break;
				case "muli":
					registers[curr.arg3] = registers[curr.arg1] * curr.arg2;
					break;
				case "banr":
					registers[curr.arg3] = registers[curr.arg1] & registers[curr.arg2];
					break;
				case "bani":
					registers[curr.arg3] = registers[curr.arg1] & curr.arg2;
					break;
				case "borr":
					registers[curr.arg3] = registers[curr.arg1] | registers[curr.arg2];
					break;
				case "bori":
					registers[curr.arg3] = registers[curr.arg1] | curr.arg2;
					break;
				case "setr":
					registers[curr.arg3] = registers[curr.arg1];
					break;
				case "seti":
				registers[curr.arg3] = curr.arg1;
					break;
				case "gtir":
					if(curr.arg1 > registers[curr.arg2]) registers[curr.arg3] = 1;
					else registers[curr.arg3] = 0;
					break;
				case "gtri":
					if(registers[curr.arg1] > curr.arg2) registers[curr.arg3] = 1;
					else registers[curr.arg3] = 0;
					break;
				case "gtrr":
					if(registers[curr.arg1] > registers[curr.arg2]) registers[curr.arg3] = 1;
					else registers[curr.arg3] = 0;
					break;
				case "eqir":
					if(curr.arg1 == registers[curr.arg2]) registers[curr.arg3] = 1;
					else registers[curr.arg3] = 0;
					break;
				case "eqri":
					if(registers[curr.arg1] == curr.arg2) registers[curr.arg3] = 1;
					else registers[curr.arg3] = 0;
					break;
				case "eqrr":
					if(registers[curr.arg1] == registers[curr.arg2]) registers[curr.arg3] = 1;
					else registers[curr.arg3] = 0;
					break;
			}
			
			++registers[ip];
		}
		
		for(int i = 0; i < registers.length; ++i) {
			System.out.print(registers[i] + " ");
		}
		System.out.println();
	}
}

class Instruction {
	public String op;
	public int arg1;
	public int arg2;
	public int arg3;
	
	public Instruction(String o, int a1, int a2, int a3) {
		op = o;
		arg1 = a1;
		arg2 = a2;
		arg3 = a3;
	}
}