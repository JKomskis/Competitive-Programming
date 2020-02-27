import java.util.*;

public class jabuke {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int[] triX = new int[3];
		int[] triY = new int[3];
		//int[] treeX = new int[4];
		//int[] treeY = new int[4];
		
		for(int i = 0; i < 3; ++i) {
			triX[i] = in.nextInt();
			triY[i] = in.nextInt();
		}
		
		double triArea = shoelace(triX, triY);
		int numTrees = in.nextInt();
		int counter = 0;
		for(int i = 0; i < numTrees; ++i) {
			int pX = in.nextInt();
			int pY = in.nextInt();
			
			int[] treeX = {triX[0], triX[1], pX};
			int[] treeY = {triY[0], triY[1], pY};
			double treeArea = shoelace(treeX, treeY);
			treeX = new int[]{triX[1], triX[2], pX};
			treeY = new int[]{triY[1], triY[2], pY};
			treeArea += shoelace(treeX, treeY);
			treeX = new int[]{triX[0], triX[2], pX};
			treeY = new int[]{triY[0], triY[2], pY};
			treeArea += shoelace(treeX, treeY);
			//System.out.println("tree area " + treeArea);
			if(Math.abs(treeArea - triArea) < 0.0000001) {
				++counter;
			}
		}
		System.out.println(triArea);
		System.out.println(counter);
		
	}
	
	public static double shoelace(int[] x, int[] y) {
		double area = 0;
		for(int i = 0; i < x.length; ++i) {
			area += x[i] * y[ (i+1)%x.length ];
			area -= x[ (i+1)%x.length ] * y[i];
		}
		return Math.abs(area) / 2;
	}
}