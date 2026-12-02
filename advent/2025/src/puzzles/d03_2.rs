use std::{cmp, io};

pub fn solve() -> String {
    let mut ans = 0;
    for line in io::stdin().lines().map(|line| line.unwrap().chars().map(|char| char.to_digit(10).unwrap()).collect::<Vec<u32>>()) {
        let mut joltage = 0_u64;
        let mut start_idx = 0;
        for i in (0..=11).rev() {
            let end_idx = line.len() - i - 1;
            let mut max = 0;
            let mut max_idx = 0;
            for j in start_idx..=end_idx {
                if line[j] > max {
                    max = cmp::max(max, line[j]);
                    max_idx = j;
                }
            }

            joltage = joltage * 10 + max as u64;
            start_idx = max_idx + 1;
        }

        // println!("Joltage: {}", joltage);
        ans += joltage;
    }

    ans.to_string()
}
