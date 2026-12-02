use std::{collections::HashMap, io};

pub fn solve() -> String {
    let mut frequencies_map = HashMap::new();
    io::stdin()
        .lines()
        .map(|line| line.unwrap().parse::<i32>().unwrap())
        .for_each(|x| {
            frequencies_map.insert(x, frequencies_map.get(&x).unwrap_or(&0) + 1);
        });

    let mut frequencies = frequencies_map
        .iter()
        .map(|(key, val)| (*key, *val))
        .collect::<Vec<(i32, i32)>>();
    frequencies.sort_by(|a, b| b.1.cmp(&a.1));

    (frequencies[0].0 * frequencies[1].0 * frequencies[2].0).to_string()
}
