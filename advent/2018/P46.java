import java.util.*;

public class P46 {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		List<Group> immuneSystem = new ArrayList<>();
		List<Group> infection = new ArrayList<>();
		List<Group> current = immuneSystem;
		
		in.nextLine();
		while(in.hasNext()) {
			String line = in.nextLine();
			//System.out.println(line);
			if(line.isEmpty()) {
				in.nextLine();
				current = infection;
				continue;
			}
			
			int numUnits = Integer.parseInt(line.substring(0, line.indexOf(" ")));
			int hitPoints = Integer.parseInt(stringBetween(line, "with ", "hit points"));
			//System.out.println(numUnits + " " + hitPoints);
			
			boolean hasImmunities = line.indexOf("immune") != -1;
			boolean hasWeaknesses = line.indexOf("weak") != -1;
			boolean immunitiesBeforeWeaknesses = false;
			if(hasImmunities && hasWeaknesses) {
				immunitiesBeforeWeaknesses = line.indexOf("immune") < line.indexOf("weak");
			}
			String immunities = "";
			String weaknesses = "";
			if(hasImmunities) {
				if(hasWeaknesses && immunitiesBeforeWeaknesses) {
					immunities = stringBetween(line, "immune to", ";");
				} else {
					immunities = stringBetween(line, "immune to", ")");
				}
			}
			if(hasWeaknesses) {
				if(hasImmunities && !immunitiesBeforeWeaknesses) {
					weaknesses = stringBetween(line, "weak to", ";");
				} else {
					weaknesses = stringBetween(line, "weak to", ")");
				}
			}
			List<String> immunitiesList = Arrays.asList(immunities.split(", "));
			List<String> weaknessesList = Arrays.asList(weaknesses.split(", "));
			
			//System.out.println(immunitiesList + " " + weaknessesList);
			
			String[] attack = stringBetween(line, "an attack that does", "damage").split(" ");
			int attackDamage = Integer.parseInt(attack[0]);
			String attackType = attack[1];
			
			int initiative = Integer.parseInt(stringBetween(line, "initiative", null));
			
			Group group = new Group(numUnits, hitPoints, attackDamage, initiative, attackType, weaknessesList, immunitiesList);
			current.add(group);
			System.out.println(group);
			System.out.println("attack type " + group.attackType + " weaknesses " + group.weaknesses + " immunities " + group.immunities);
		}
		
		for(Group g: immuneSystem) {
			g.attackDamage += 39;
		}
		
		while(!immuneSystem.isEmpty() && !infection.isEmpty()) {
		List<Group> allGroups = new ArrayList<>(immuneSystem);
		allGroups.addAll(infection);
		
		//target phase
		Collections.sort(allGroups, (Group a, Group b) -> {
			if(a.effectivePower() > b.effectivePower()) {
				return -1;
			}
			if(a.effectivePower() < b.effectivePower()) {
				return 1;
			}
			if(a.initiative > b.initiative) {
				return -1;
			}
			return 1;
		});
		
		//System.out.println(allGroups);
		
		HashMap<Group, Group> attacking = new HashMap<>();
		for(Group g: allGroups) {
			Group maxGroup = null;
			int maxDamage = 0;
			if(immuneSystem.contains(g)) {
				for(Group infGroup: infection) {
					if(attacking.containsValue(infGroup)) continue;
					int attackDamage = g.attack(infGroup);
					if(attackDamage > maxDamage) {
						maxDamage = attackDamage;
						maxGroup = infGroup;
					} else if(attackDamage == maxDamage) {
						if(maxGroup == null ||infGroup.effectivePower() > maxGroup.effectivePower()) {
							maxDamage = attackDamage;
							maxGroup = infGroup;
						} else if(infGroup.effectivePower() == maxGroup.effectivePower()) {
							if(maxGroup == null || infGroup.initiative > maxGroup.initiative) {
								maxDamage = attackDamage;
								maxGroup = infGroup;
							}
						}
					}
				}
			} else if(infection.contains(g)) {
				for(Group immGroup: immuneSystem) {
					if(attacking.containsValue(immGroup)) continue;
					int attackDamage = g.attack(immGroup);
					if(attackDamage > maxDamage) {
						maxDamage = attackDamage;
						maxGroup = immGroup;
					} else if(attackDamage == maxDamage) {
						if(maxGroup == null || immGroup.effectivePower() > maxGroup.effectivePower()) {
							maxDamage = attackDamage;
							maxGroup = immGroup;
						} else if(immGroup.effectivePower() == maxGroup.effectivePower()) {
							if(maxGroup == null || immGroup.initiative > maxGroup.initiative) {
								maxDamage = attackDamage;
								maxGroup = immGroup;
							}
						}
					}
				}
			}
			
			if(maxDamage > 0) {
				attacking.put(g, maxGroup);
				
			}
		}
		//System.out.println(attacking);
		
		//attack phase
		Collections.sort(allGroups, (Group a, Group b) -> {
			return b.initiative - a.initiative;
		});
		
		for(Group g: allGroups) {
			if(immuneSystem.contains(g) || infection.contains(g)) {
				//skip group if it couldn't find a target or it has no units left
				if(attacking.get(g) == null || g.units <= 0) continue;
				
				Group attacked = attacking.get(g);
				//System.out.println(g + " attacking for " + g.attack(attacked) + " damage killing " + g.attack(attacked)/attacked.hitPoints + " units.");
				attacked.units -= g.attack(attacked) / attacked.hitPoints;
				//don't allow negative numbers of units
				if(attacked.units < 0) attacked.units = 0;
			}
		}
		
		//remove all groups with no units left
		for(int i = 0; i < immuneSystem.size(); ++i) {
			if(immuneSystem.get(i).units <= 0) {
				immuneSystem.remove(i);
				--i;
			}
		}
		for(int i = 0; i < infection.size(); ++i) {
			if(infection.get(i).units <= 0) {
				infection.remove(i);
				--i;
			}
		}
		}
		
		int units = 0;
		if(immuneSystem.isEmpty()) {
			System.out.println("infection wins");
			for(Group g: infection) {
				units += g.units;
			}
		} else {
			System.out.println("immune system wins");
			for(Group g: immuneSystem) {
				units += g.units;
			}
		}
		System.out.println(units);
	}
	
	public static String stringBetween(String text, String start, String end) {
		//System.out.println(text + "\n" + start + " " + end);
		int startIdx = text.indexOf(start) + start.length();
		if(end == null) {
			return text.substring(startIdx).trim();
		} else {
			int endIdx = text.indexOf(end, startIdx+1);
			return text.substring(startIdx, endIdx).trim();
		}
	}
}

class Group {
	public int units, hitPoints, attackDamage, initiative;
	public String attackType;
	public List<String> weaknesses;
	public List<String> immunities;
	
	public Group(int u, int hp, int ad, int i, String at, List<String> w, List<String> imm) {
		units = u;
		hitPoints = hp;
		attackDamage = ad;
		initiative = i;
		attackType = at;
		weaknesses = w;
		immunities = imm;
	}
	
	public int effectivePower() {
		return units * attackDamage;
	}
	
	public int attack(Group other) {
		int baseDamage = effectivePower();
		for(String weakness: other.weaknesses) {
			if(weakness.equals(attackType)) {
				return baseDamage * 2;
			}
		}
		for(String immunity: other.immunities) {
			if(immunity.equals(attackType)) {
				return 0;
			}
		}
		return baseDamage;
	}
	
	public String toString() {
		return "(units: " + units + " hitPoints " + hitPoints + " attackDamage " + attackDamage + " initiative " + initiative + ")"; 
	}
}