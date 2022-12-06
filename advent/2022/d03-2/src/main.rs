use std::collections::HashSet;
use std::io;

fn main() {
    let mut total_priority: u32 = 0;
    let mut group = [HashSet::new(), HashSet::new(), HashSet::new()];
    for (line_num, line) in io::stdin().lines().map(|x| x.unwrap()).enumerate() {
        for c in line.chars() {
            group[line_num % 3].insert(c);
        }
        if (line_num % 3) == 2 {
            let common: HashSet<char> = group[0].intersection(&group[1]).copied().collect();
            let common: HashSet<char> = common.intersection(&group[2]).copied().collect();

            for item in common {
                let mut priority = (item.to_lowercase().next().unwrap() as u32) - ('a' as u32) + 1;
                if item.is_uppercase() {
                    priority += 26;
                }
                //println!("{}: {}", item, priority);
                total_priority += priority;
            }
            for elf in &mut group {
                elf.clear();
            }
        }
    }

    println!("Answer for part 2 is: {}", total_priority);
}
