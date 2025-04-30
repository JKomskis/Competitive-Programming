use std::{collections::HashSet, io::stdin};

struct Range {
    start: u64,
    end: u64,
}

impl Range {
    fn contains(&self, val: u64) -> bool {
        self.start <= val && val <= self.end
    }
}

pub fn solve() -> String {
    let mut seeds_str = String::new();
    stdin().read_line(&mut seeds_str).unwrap();

    let seeds_str_parts = seeds_str.split_ascii_whitespace();
    let mut sources: HashSet<u64> = seeds_str_parts
        .skip(1)
        .map(|seed_str| seed_str.parse::<u64>().unwrap())
        .collect();

    let mut new_sources = sources.clone();
    for line in stdin().lines().skip(1).map(|line| line.unwrap()) {
        if line.is_empty() {
            sources = new_sources.clone();
            continue;
        }

        let parts: Vec<&str> = line.split_ascii_whitespace().collect();

        let destination_start = parts[0].parse::<u64>();
        if let Ok(val) = destination_start {
            let source_start = parts[1].parse::<u64>().unwrap();
            let range_length = parts[2].parse::<u64>().unwrap();

            let dest_range = Range {
                start: destination_start.unwrap(),
                end: val + range_length - 1,
            };
            let source_range = Range {
                start: source_start,
                end: source_start + range_length - 1,
            };

            for seed in &sources {
                if source_range.contains(*seed) {
                    let new_seed = seed - source_range.start + dest_range.start;
                    new_sources.insert(new_seed);
                    new_sources.remove(seed);
                }
            }
        }
    }
    new_sources.iter().min().unwrap().to_string()
}
