import java.util.*;

public class P21 {
	public static void main(String[] args) {
		int serialNum = 5791;
		
		int maxX = 0;
		int maxY = 0;
		int maxPower = Integer.MIN_VALUE;
		for(int i = 1; i <=298; ++i) {
			for(int j = 1; j <= 298; ++j) {
				int totalPower = 0;
				
				for(int ii = i; ii <= i+2; ++ii) {
					for(int jj = j; jj <= j+2; ++jj) {
						int cellPower = ii+10;
						cellPower *= jj;
						cellPower += serialNum;
						cellPower *= ii+10;
						cellPower = (cellPower/100) % 10;
						cellPower -= 5;
						
						totalPower += cellPower;
					}
				}
				
				if(totalPower > maxPower) {
					maxPower = totalPower;
					maxX = i;
					maxY = j;
				}
			}
		}
		
		System.out.println(maxX + "," + maxY);
	}

}