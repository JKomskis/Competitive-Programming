use std::{collections::HashSet, io};

pub fn solve() -> String {
    io::stdin()
        .lines()
        .map(|line| line.unwrap())
        .map(|line| {
            let parts: Vec<&str> = line.split(|char| char == ':' || char == '|').collect();
            let winning_numbers: HashSet<i32> = parts[1]
                .split_ascii_whitespace()
                .map(|num| num.parse().unwrap())
                .collect();

            let my_numbers: HashSet<i32> = parts[2]
                .split_ascii_whitespace()
                .map(|num| num.parse().unwrap())
                .collect();

            let num_matching = winning_numbers.intersection(&my_numbers).count();
            if num_matching > 0 {
                2_i32.pow(num_matching as u32 - 1)
            } else {
                0
            }
        })
        .sum::<i32>()
        .to_string()
}
