use std::{collections::HashMap, io};

pub fn solve() -> String {
    io::stdin()
        .lines()
        .map(|line| line.unwrap())
        .map(|line| -> u32 {
            let mut max_values = HashMap::new();

            let contents_start = ": ";
            let contents = &line[line.find(contents_start).unwrap() + contents_start.len()..];
            for round in contents.split("; ") {
                for part in round.split(", ") {
                    let (num, color) = scan_fmt!(part, "{d} {}", u32, String).unwrap();

                    let new_value = std::cmp::max(*max_values.get(&color).unwrap_or(&0), num);
                    max_values.insert(color, new_value);
                }
            }

            max_values.values().fold(1, |acc, x| acc * x)
        })
        .sum::<u32>()
        .to_string()
}
