use std::{collections::HashSet, io};

pub fn solve() -> String {
    io::stdin()
        .lines()
        .map(|line| line.unwrap())
        .map(|line| {
            let contents_start = ": ";
            let contents = &line[line.find(contents_start).unwrap() + contents_start.len()..];

            let numbers_split = contents.find('|').unwrap();
            let winning_numbers = contents[..numbers_split]
                .trim()
                .split_whitespace()
                .map(|n| n.trim().parse::<i32>().unwrap())
                .collect::<HashSet<_>>();
            let card_numbers = contents[numbers_split + 1..]
                .trim()
                .split_whitespace()
                .map(|n| n.trim().parse::<i32>().unwrap())
                .collect::<Vec<_>>();

            let num_matching = card_numbers.iter().fold(0, |acc, x| {
                acc + if winning_numbers.contains(x) { 1 } else { 0 }
            });

            2_i32.pow(num_matching - 1)
        })
        .sum::<i32>()
        .to_string()
}
