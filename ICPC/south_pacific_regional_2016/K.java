import java.util.*;

public class K{
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		String secret = in.next();
		secret = secret.toLowerCase();
		int kangScore = 0;
		int kiwiScore = 0;
		for(int i = 0; i < secret.length(); ++i){
			char c = secret.charAt(i);
			switch(c){
				case 'a':
					kangScore += 2;
					break;
				case 'b':
					kiwiScore++;
					break;
				case 'd':
					kiwiScore++;
					break;
				case 'g':
					kangScore++;
					break;
				case 'i':
					kiwiScore += 3;
					break;
				case 'k':
					kiwiScore++;
					kangScore++;
					break;
				case 'n':
					kangScore++;
					break;
				case 'o':
					kangScore+= 2;
					break;
				case 'r':
					kiwiScore++;
					kangScore++;
					break;
				case 'w':
					kiwiScore++;
					break;
			}
		}
		if(kangScore > kiwiScore){
			System.out.println("Kangaroos");
		} else if (kangScore < kiwiScore){
			System.out.println("Kiwis");
		} else {
			System.out.println("Feud continues");
		}
	}
}