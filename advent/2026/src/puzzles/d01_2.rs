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

    let ids_count = frequencies.len();
    (frequencies[ids_count - 1].0 * frequencies[ids_count - 2].0 * frequencies[ids_count - 3].0).to_string()
}
