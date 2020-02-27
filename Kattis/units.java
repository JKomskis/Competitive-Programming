import java.util.*;

public class units {
	public static void main(String[] args){
		Scanner in = new Scanner(System.in);
		
		int numUnits;
		
		while((numUnits = in.nextInt()) != 0) {
		
			HashMap<String, HashSet<Fraction>> graph = new HashMap<>();
			
			
			for(int i = 0; i < numUnits; ++i) {
				String unit = in.next();
				graph.put(unit, new HashSet<>());
			}
			
			for(int i = 0; i < numUnits-1; ++i) {
				String from = in.next();
				in.next(); //get rid of =
				int factor = in.nextInt();
				String to = in.next();
				
				graph.get(from).add(new Fraction(factor, 1, from, to));
				graph.get(to).add(new Fraction(1, factor, to, from));
			}
			
			/*for(Map.Entry<String, HashSet<Fraction>> entry: graph.entrySet()) {
				System.out.println(entry.getKey() + "->" + entry.getValue());
			}*/
			
			
			String largestUnit = "";
			for(Map.Entry<String, HashSet<Fraction>> entry: graph.entrySet()) {
				boolean largest = true;
				for(Fraction f: entry.getValue()) {
					if(f.isLessThanOne()) {
						largest = false;
						break;
					}
					if(largest) {
						largestUnit = entry.getKey();
						break;
					}
				}
			}
			
			//System.out.println("Largest Unit: " + largestUnit);
			
			HashMap<String, Fraction> conversions = new HashMap<>();
			Queue<String> queue = new LinkedList<>();
			Queue<Fraction> partialFactors = new LinkedList<>();
			queue.add(largestUnit);
			partialFactors.add(new Fraction(1, 1, largestUnit, largestUnit));
			while(queue.size() != 0) {
				String currUnit = queue.poll();
				Fraction currFactor = partialFactors.poll();
				
				conversions.put(currUnit, currFactor);
				for(Fraction f: graph.get(currUnit)) {
					if(!conversions.containsKey(f.to)) {
						queue.add(f.to);
						
						partialFactors.add(new Fraction( currFactor, f, largestUnit, f.to) );
						
					}
				}
				
			}
			
			//System.out.println(conversions);
			
			ArrayList<Fraction> finalConversions = new ArrayList<>(conversions.values());
			Collections.sort(finalConversions);
			//System.out.println(finalConversions);
			
			Fraction largestUnitFrac = finalConversions.get(0);
			largestUnit = largestUnitFrac.to;
			
			System.out.print("1" + largestUnit);
			for(int i = 1; i < finalConversions.size(); ++i) {
				System.out.print(" = " + largestUnitFrac.denom * finalConversions.get(i).num / ( largestUnitFrac.num * finalConversions.get(i).denom ) + finalConversions.get(i).to );
			}
			System.out.println();
			
		}
	}
}

class Fraction implements Comparable<Fraction>{
	public int num;
	public int denom;
	public String from;
	public String to;
	
	public Fraction(int n, int d, String f, String t) {
		num = n;
		denom = d;
		from = f;
		to = t;
	}
	
	public Fraction(Fraction f1, Fraction f2, String f, String t) {
		//System.out.println(f + " " + t + " >>>> " + f1 + " " + f2);
		from = f;
		to = t;
		
		int num1 = f1.num;
		int num2 = f2.num;
		int denom1 = f1.denom;
		int denom2 = f2.denom;
		if(num1 % denom2 == 0) {
			num1 = num1 / denom2;
			denom2 = 1;
		}
		
		if(num2 % denom1 == 0) {
			num2 = num2 / denom1;
			denom1 = 1;
		}
		
		num = num1 * num2;
		denom = denom1 * denom2;
		
		if(num % denom == 0) {
			num = num / denom;
			denom = 1;
		}
		
	}
	
	public boolean isLessThanOne() {
		return num < denom;
	}
	
	public String toString() {
		return from + "->" + to + " " + num + "/" + denom;
	}
	
	public int compareTo(Fraction other) {
		double thisFrac = (double)(this.num)/(double)(this.denom);
		double otherFrac = (double)(other.num)/(double)(other.denom);
		if(thisFrac < otherFrac) return -1;
		return 1;
	}
}