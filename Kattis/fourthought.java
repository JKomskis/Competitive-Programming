import java.util.*;

public class fourthought {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cases = in.nextInt();
		while(cases-- > 0) {
			int n = in.nextInt();
			boolean solution = false;
			for(int a = 1000; a < 1004; ++a) {
				for(int b = 1000; b < 1004; ++b) {
					for(int c = 1000; c < 1004; ++c) {
						ArrayList<Integer> nums = new ArrayList<>();
						nums.add(4);
						nums.add(a);
						nums.add(4);
						nums.add(b);
						nums.add(4);
						nums.add(c);
						nums.add(4);
						//4 + 4 + 4 + 4
						//System.out.println(a + " " + b + " " + c);
						
						for(int i = 0; i < nums.size(); ++i) {
							if(nums.get(i) == 1002 || nums.get(i) == 1003) {
								//System.out.println(i);
								int n1 = nums.remove(i-1);
								int op = nums.remove(i-1);
								int n2 = nums.remove(i-1);
								nums.add(i-1, operation(n1, op, n2));
								i = 0;
							}
							//System.out.println(nums);
						}
						for(int i = 0; i < nums.size(); ++i) {
							 if(nums.get(i) == 1000 || nums.get(i) == 1001) {
								//System.out.println(i);
								int n1 = nums.remove(i-1);
								int op = nums.remove(i-1);
								int n2 = nums.remove(i-1);
								nums.add(i-1, operation(n1, op, n2));
								i = 0;
							}
							//System.out.println(nums);
						}
						//System.out.println(nums.get(0));
						
						if(nums.get(0) == n) {
							System.out.println("4 " + print(a) + print(b) + print(c) + "= " + n);
							solution = true;
							break;
						}
						
					}
					if(solution) break;
				}
				if(solution) break;
			}
			if(!solution) {
				System.out.println("no solution");
			}
		}
	}
	
	public static int operation(int n1, int op, int n2) {
		switch(op){
		case 1000:
			return n1 + n2;
		case 1001:
			return n1 - n2;
		case 1002:
			return n1 * n2;
		case 1003:
			return n1 / n2;
		default:
			return 0;
		}
	}
	
	public static String print(int op) {
		String str = "";
		switch(op){
			case 1000:
				str = "+";
				break;
			case 1001:
				str = "-";
				break;
			case 1002:
				str = "*";
				break;
			case 1003:
				str = "/";
				break;
		}
		str += " 4 ";
		return str;
	}
}