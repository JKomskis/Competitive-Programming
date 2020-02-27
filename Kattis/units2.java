import java.util.*;

public class units2 {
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
				double factor = in.nextDouble();
				String to = in.next();
				
				graph.get(from).add(new Fraction(factor/1, from, to));
				graph.get(to).add(new Fraction(1/factor, to, from));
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
			partialFactors.add(new Fraction(1, largestUnit, largestUnit));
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
				System.out.print(" = " + Math.round(finalConversions.get(i).frac / largestUnitFrac.frac) + finalConversions.get(i).to );
			}
			System.out.println();
			
		}
	}
}

class Fraction implements Comparable<Fraction>{
	double frac;
	public String from;
	public String to;
	
	public Fraction(double frac, String f, String t) {
		this.frac = frac;
		from = f;
		to = t;
	}
	
	public Fraction(Fraction f1, Fraction f2, String f, String t) {
		//System.out.println(f + " " + t + " >>>> " + f1 + " " + f2);
		from = f;
		to = t;
		
		frac = f1.frac * f2.frac;
		
	}
	
	public boolean isLessThanOne() {
		return frac < 1;
	}
	
	public String toString() {
		return from + "->" + to + " " + frac;
	}
	
	public int compareTo(Fraction other) {
		if(this.frac < other.frac) {
			return -1;
		}
		return 1;
	}
}