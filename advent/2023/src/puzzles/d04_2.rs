use std::{collections::HashSet, io};

pub fn solve() -> String {
    let lines = io::stdin()
        .lines()
        .map(|line| line.unwrap())
        .collect::<Vec<_>>();

    let mut quantities = vec![1_i64; lines.len()];

    for (card_num, line) in lines.iter().enumerate() {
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

        for next_card in card_num + 1..card_num + 1 + num_matching {
            quantities[next_card] += quantities[card_num];
        }
    }

    quantities.iter().sum::<i64>().to_string()
}
