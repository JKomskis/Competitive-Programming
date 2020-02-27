import java.util.*;

public class B{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		int cases = in.nextInt();
		int ang1;
		int ang2;
		int ang3;
		for(; cases > 0; --cases){
			ang1 = in.nextInt();
			ang2 = in.nextInt();
			ang3 = in.nextInt();
			if(ang1 == 0 || ang1 == 180 ||
				ang2 == 0 || ang2 == 180 ||
				ang3 == 0 || ang3 == 180){
					System.out.println("NO");
			} else if(ang1 + ang2 + ang3 == 180){
				System.out.println("YES");
			} else {
				System.out.println("NO");
			}
		}
		
	}
	
}