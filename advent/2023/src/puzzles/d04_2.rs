use std::{collections::HashSet, io};

pub fn solve() -> String {
    let mut quantities = Vec::new();
    io::stdin()
        .lines()
        .map(|line| line.unwrap())
        .for_each(|line| {
            let parts: Vec<&str> = line.split(|char| char == ':' || char == '|').collect();
            let card_num = parts[0]
                .split_ascii_whitespace()
                .nth(1)
                .unwrap()
                .parse::<usize>()
                .unwrap();

            if quantities.len() < card_num {
                quantities.push(1);
            }

            let winning_numbers: HashSet<i32> = parts[1]
                .split_ascii_whitespace()
                .map(|num| num.parse().unwrap())
                .collect();

            let my_numbers: HashSet<i32> = parts[2]
                .split_ascii_whitespace()
                .map(|num| num.parse().unwrap())
                .collect();

            let num_matching = winning_numbers.intersection(&my_numbers).count();
            for i in 1..=num_matching {
                let card_copy = card_num + i;
                if quantities.len() < card_copy {
                    quantities.push(1);
                }

                quantities[card_copy - 1] += quantities[card_num - 1];
            }
        });

    quantities.iter().sum::<i32>().to_string()
}
