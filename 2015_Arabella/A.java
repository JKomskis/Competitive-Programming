import java.util.*;

public class A{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int cases = in.nextInt();
		int op1;
		String operator;
		int op2;
		for(; cases > 0; --cases){
			op1 = in.nextInt();
			operator = in.next();
			op2 = in.nextInt();
			switch(operator){
				case "!=":
					if(op1 != op2)
						System.out.println("true");
					else
						System.out.println("false");
					break;
				case "==":
					if(op1 == op2)
						System.out.println("true");
					else
						System.out.println("false");
					break;
				case "<":
					if(op1 < op2)
						System.out.println("true");
					else
						System.out.println("false");
					break;
				case ">":
					if(op1 > op2)
						System.out.println("true");
					else
						System.out.println("false");
					break;
				case "<=":
					if(op1 <= op2)
						System.out.println("true");
					else
						System.out.println("false");
					break;
				case ">=":
					if(op1 >= op2)
						System.out.println("true");
					else
						System.out.println("false");
					break;
			}
		}
		
	}
	
}