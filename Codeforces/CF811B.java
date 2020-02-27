import java.util.*;

public class CF811B {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int numPages = in.nextInt();
		int numSortings = in.nextInt();
		
		int[] pages = new int[numPages];
		for(int i = 0; i < numPages; ++i) {
			pages[i] = in.nextInt();
		}
		
		for(int i = 1; i <= numSortings; ++i) {
			int lowerBoundary = in.nextInt()-1;
			int upperBoundary = in.nextInt()-1;
			int pageOfInterest = in.nextInt()-1;
			
			boolean moved = true;
			if( pageOfInterest < ( (upperBoundary - lowerBoundary) / 2 + lowerBoundary ) ) {
				moved = checkLowerPages(pages, lowerBoundary, upperBoundary, pageOfInterest);
			} else {
				moved = checkUpperPages(pages, lowerBoundary, upperBoundary, pageOfInterest);
			}
			
			if(moved) {
				System.out.println("No");
			} else {
				System.out.println("Yes");
			}
		}
		
	}
	
	public static boolean checkLowerPages(int[] pages, int lowerBoundary, int upperBoundary, int pageOfInterest) {
		//System.out.println("lower: " + lowerBoundary + " " + upperBoundary + " " + pageOfInterest);
		int numberOfLowerPages = pageOfInterest - lowerBoundary;
		
		for(int i = lowerBoundary; i <= upperBoundary; ++i) {
			if(pages[i] < pages[pageOfInterest]) {
				if(numberOfLowerPages == 0) {
					return true;
				}
				--numberOfLowerPages;
			}
		}
		
		if(numberOfLowerPages != 0) {
			return true;
		}
		return false;
	}
	
	public static boolean checkUpperPages(int[] pages, int lowerBoundary, int upperBoundary, int pageOfInterest) {
		//System.out.println("upper: " + lowerBoundary + " " + upperBoundary + " " + pageOfInterest);
		int numberOfHigherPages = upperBoundary - pageOfInterest;
		
		for(int i = lowerBoundary; i <= upperBoundary; ++i) {
			if(pages[i] > pages[pageOfInterest]) {
				if(numberOfHigherPages == 0) {
					return true;
				}
				--numberOfHigherPages;
			}
		}
		
		if(numberOfHigherPages != 0) {
			return true;
		}
		return false;
	}
}