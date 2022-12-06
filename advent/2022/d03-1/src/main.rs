use std::collections::HashSet;
use std::io;

fn main() {
    let mut total_priority: u32 = 0;
    for line in io::stdin().lines().map(|x| x.unwrap()) {
        let mut first_compartment = HashSet::new();
        let mut second_compartment = HashSet::new();
        let line_len = line.len();
        for (idx, c) in line.chars().enumerate() {
            if idx < (line_len / 2) {
                first_compartment.insert(c);
            } else {
                second_compartment.insert(c);
            }
        }
        for item in first_compartment.intersection(&second_compartment) {
            let mut priority = (item.to_lowercase().next().unwrap() as u32) - ('a' as u32) + 1;
            if item.is_uppercase() {
                priority += 26;
            }
            //println!("{}: {}", item, priority);
            total_priority += priority;
        }
    }

    println!("Answer for part 1 is: {}", total_priority);
}
